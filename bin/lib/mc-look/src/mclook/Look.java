package mclook;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.screenshot.TestScreenshotOptions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

/**
 * mc-look's client half: join a server that is not this client's own, look, and leave.
 *
 * <p>Fabric's client gametest has no way to join an outside address (its dedicated server context
 * runs in this JVM, in the client's environment, so a server-only mod never loads in it), so this
 * opens the game's own connect screen. Everything it is told comes from {@code look.properties} in
 * the folder named by {@code MC_LOOK}; everything it tells mc-look goes to {@code status} there,
 * one line at a time: {@code joined <name>}, {@code shot <png> in <dimension> at <x y z> facing <yaw pitch>},
 * {@code failed <why>}. Between
 * joining and the first shot it waits for a file {@code go}, which mc-look writes once the server
 * has run whatever it was asked to run after the join.
 */
public class Look implements FabricClientGameTest {
	private static final int TPS = 20;

	@Override
	public void runTest(ClientGameTestContext context) {
		Path dir = Path.of(System.getenv("MC_LOOK"));
		Properties props = new Properties();
		try {
			props.load(Files.newBufferedReader(dir.resolve("look.properties")));
		} catch (IOException e) {
			throw new AssertionError("mc-look: cannot read look.properties in " + dir, e);
		}
		String address = props.getProperty("address");
		int joinTimeout = Integer.parseInt(props.getProperty("joinSeconds", "120")) * TPS;
		int settle = Integer.parseInt(props.getProperty("waitSeconds", "5")) * TPS;
		List<String[]> shots = new ArrayList<>();
		for (String shot : props.getProperty("shots", "arrival").split(",")) shots.add(shot.split(":"));

		String name = context.computeOnClient(mc -> mc.getUser().getName());
		status(dir, "connecting " + name + " " + address);
		context.runOnClient(mc -> ConnectScreen.startConnecting(new TitleScreen(), mc, ServerAddress.parseString(address),
			new ServerData("mc-look", address, ServerData.Type.OTHER), false, null));

		// In: a player and a level, and no loading or connecting screen over them.
		try {
			context.waitFor(mc -> kicked(mc) || inWorld(mc), joinTimeout);
		} catch (AssertionError | RuntimeException timeout) {
			fail(context, dir, "never got into the world in " + joinTimeout / TPS + "s; on screen: " + screenName(context));
		}
		if (context.computeOnClient(Look::kicked)) fail(context, dir, "disconnected while joining: " + reason(context));
		status(dir, "joined " + name);

		// mc-look runs the after-join commands, then says go.
		Path go = dir.resolve("go");
		for (int waited = 0; !Files.exists(go); waited += 5) {
			if (waited > 120 * TPS) fail(context, dir, "mc-look never said go");
			context.waitTicks(5);
			if (context.computeOnClient(Look::kicked)) fail(context, dir, "disconnected waiting for the server's commands: " + reason(context));
		}

		waitWatching(context, dir, settle);
		for (String[] shot : shots) {
			if (shot.length >= 3) {
				float yaw = Float.parseFloat(shot[1]), pitch = Float.parseFloat(shot[2]);
				context.runOnClient(mc -> {
					if (mc.player != null) mc.player.absSnapRotationTo(yaw, pitch);
				});
				// A turn shows chunks the last frame had no reason to draw.
				waitWatching(context, dir, 2 * TPS);
			}
			Path kept = keep(context, dir, shot[0]);
			status(dir, "shot " + kept + " " + where(context));
		}

		context.runOnClient(mc -> mc.disconnect(new TitleScreen(), false));
		context.waitForScreen(TitleScreen.class);
		status(dir, "done");
	}

	/** Wait, but notice a kick as it happens rather than after the next shot. */
	private static void waitWatching(ClientGameTestContext context, Path dir, int ticks) {
		for (int left = ticks; left > 0; left -= 5) {
			context.waitTicks(Math.min(5, left));
			if (context.computeOnClient(Look::kicked)) fail(context, dir, "disconnected: " + reason(context));
		}
	}

	/** Where the camera stood for a picture, so a picture can be checked against where it should be. */
	private static String where(ClientGameTestContext context) {
		return context.computeOnClient(mc -> mc.player == null || mc.level == null ? "(no player)"
			: String.format(java.util.Locale.ROOT, "in %s at %.2f %.2f %.2f facing %.0f %.0f", mc.level.dimension().identifier(),
				mc.player.getX(), mc.player.getY(), mc.player.getZ(), mc.player.getYRot(), mc.player.getXRot()));
	}

	private static boolean inWorld(Minecraft mc) {
		Screen screen = mc.gui.screen();
		return mc.player != null && mc.level != null && !(screen instanceof LevelLoadingScreen) && !(screen instanceof ConnectScreen);
	}

	private static boolean kicked(Minecraft mc) {
		return mc.gui.screen() instanceof DisconnectedScreen;
	}

	private static String screenName(ClientGameTestContext context) {
		return context.computeOnClient(mc -> {
			Screen screen = mc.gui.screen();
			return screen == null ? "nothing (in game)" : screen.getClass().getSimpleName() + " \"" + screen.getTitle().getString() + "\"";
		});
	}

	private static String reason(ClientGameTestContext context) {
		return screenName(context);
	}

	/** A picture of what is on screen, copied out of the run folder to where mc-look collects it. */
	private static Path keep(ClientGameTestContext context, Path dir, String name) {
		Path taken = context.takeScreenshot(TestScreenshotOptions.of(name));
		Path kept = dir.resolve("shots").resolve(name + ".png");
		try {
			Files.createDirectories(kept.getParent());
			Files.copy(taken, kept, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			throw new AssertionError("mc-look: cannot copy " + taken + " to " + kept, e);
		}
		return kept;
	}

	/** What was on screen when it went wrong is a picture too, then leave on the title screen. */
	private static void fail(ClientGameTestContext context, Path dir, String why) {
		try {
			status(dir, "shot " + keep(context, dir, "failed"));
		} catch (RuntimeException | AssertionError ignored) {
			// The failure is the news, not the picture of it.
		}
		status(dir, "failed " + why);
		context.runOnClient(mc -> {
			if (mc.getConnection() != null) mc.disconnect(new TitleScreen(), false);
			mc.gui.setScreen(new TitleScreen());
		});
		context.waitForScreen(TitleScreen.class);
		throw new AssertionError("mc-look: " + why);
	}

	private static void status(Path dir, String line) {
		try {
			Files.writeString(dir.resolve("status"), line + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
		} catch (IOException e) {
			throw new AssertionError("mc-look: cannot write status in " + dir, e);
		}
	}
}

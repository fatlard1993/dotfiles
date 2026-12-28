# Minecraft

This page covers the `mc-*` commands: working on a suite of Fabric mods as one thing, getting them to players, and running the house server.

They are specific to one household's mods, listed on [GitHub](https://github.com/fatlard1993?tab=repositories), and expect them side by side in `~/Projects/minecraft`. They are here to be read and borrowed from.

## Is anything broken?

| Command | What it does |
| --- | --- |
| `mc-smoke` | the quick answer for every mod: static checks, builds what's stale, then runs the lot together |
| `mc-build` | builds every mod, and says which failed |
| `mc-test` | runs the mods' in-game tests; `--full` is the thorough run |
| `mc-dependents <mod>` | before a push: which other mods would stop compiling |
| `mc-versions` | whether every mod agrees on its Minecraft, loader and tool versions |

`mc-test` puts every mod in one game first, and runs again alone only what failed there. Starting the game costs far more than the tests do.

## Seeing one

`mc-look` starts a scratch server and a real client, goes where you tell it, and takes pictures. It is how a mod's README gets its screenshots. `mc-shots` then makes them light enough for a page.

## Getting them to players

A pack is a list of mods. Players' machines and the server each follow one, and `mc-packs` writes the packs from the mods themselves, so there is no list to forget to update. `mc-where` says which side each mod belongs on, read from the mod.

A release reaches the server the next time it starts: when a player wakes it, in the nightly restart, or now with `mc-deploy`. Neither restart interrupts a game: the nightly one is skipped while someone is on, and `mc-deploy` refuses unless you add `--now`.

## The house server

It runs on the [server](machines.md#the-server), which looks after it:

- **It sleeps.** Empty for two hours, it gives its memory back to the machine. The next player to join wakes it.
- **It comes back.** When it fails to start ten times running, the mods that last worked are put back and it tries again. If that fails too, it stays down, files a report, and tells anyone who tries to join that the fault isn't theirs.
- **It's backed up hourly**, storing only what changed. Saving pauses while the backup reads, and if a player wakes the server partway, another is taken.
- **A freeze leaves evidence.** When it stalls for four seconds with someone on, what it was doing is saved, with what else the machine was busy with.

# The desktop

This page covers the Ubuntu desktop: the bar and its menus, the launcher, windows and desktops, the drop-down terminal, wallpaper, the lock screen, and the keys that drive them.

![The desktop: a bar with nine desktops, the clock and icon-only status, over three tiled terminals](desktop.png)

It is bspwm for windows, polybar for the bar, rofi for every menu, and kitty for terminals, in one palette (Tomorrow Night), so gold always means "this one".

## The bar

Desktops are on the left, the clock in the middle, and one icon for each thing worth watching on the right. The dot between the date and the time is the moon in tonight's phase.

Icons carry no numbers. They change color as something needs attention: green, then orange, then red. For the detail, right-click.

![The battery menu: charge, time left and battery health, then power saver, power settings and charging mode](menu-battery.png)

| Icon | Click | Right-click |
| --- | --- | --- |
| terminal | drops the terminal | |
| wallpaper | next wallpaper | keep, stash, delete, sort through, fetch more |
| brightness | brighter; with shift, dimmer | set the screen, or the keyboard light |
| clipboard | paste something copied earlier | the same |
| disk | opens Files | space left, what's using it, and the trash |
| volume | mutes | pick an output, or type a level |
| processor, heat, memory | opens its menu | what's using them |
| battery | opens its menu; with shift, power saver | power saver and charging |
| network, Bluetooth | shows the connection; turns Bluetooth on or off | connect to something else |
| printer | its state, read from the printer itself | its queue |
| coffee cup | keeps the screen on | |
| power | locks | sleep, update, log out, restart, shut down. The last three ask first |

Scrolling on volume or brightness changes it. The menus are in the launcher too, so none of this needs a mouse.

## The launcher

`super + space` lists apps, best match first as you type.

![The launcher: apps and the bar's menus in one list, under the bar](launcher.png)

`super + shift + space`, on the main laptop, searches the computer in plain words: "the invoice from the plumber". Claude does the looking, with permission to read and nothing else, and each result can be opened, shown in its folder or copied.

## Windows and desktops

Windows tile, with a thin gold border on the one in use. A window alone on its desktop fills it, with no border.

There are nine desktops, on `super + 1` to `9`. A second monitor has its own, on `super + F1` to `F12`. Dock or undock and each set follows its monitor, windows and all.

## The drop-down terminal

![A terminal dropped over the top of the screen, already in the folder of the window beneath it](quake.png)

``super + ` `` drops a terminal from under the bar, and the same keys put it away. It opens in the folder of whatever was in front: a terminal's, or Downloads if you were in the browser. If there are several to choose from, it asks.

## Wallpaper

Each desktop has its own, and they change every hour. New ones come from a list of subreddits you choose, and a picture you have already had, or thrown out, is recognized even when it was cropped or saved again.

![The wallpaper menu: next, rotate all, save, stash, delete, sort through the collection, undo](menu-wallpaper.png)

**Triage** shows them one at a time, full screen, a key each: keep, stash, delete, undo.

(The one in these pictures was drawn for them.)

## The lock screen

![The lock screen: a padlock in turning rings with the time below, over the blurred desktop](lock.png)

It locks after ten minutes idle, with a warning ten seconds before, or from the bar. The rings turn and the clock runs while it's locked. That takes [a fork of slock](https://github.com/fatlard1993/slock) that can redraw its background without letting go of the keyboard, so the screen is never unlocked for a moment in between.

## Keys

| Keys | What happens |
| --- | --- |
| `super + space` | the launcher |
| ``super + ` `` | the drop-down terminal |
| `super + ctrl + Return` | a terminal |
| `super + shift + v` | paste from clipboard history |
| `super + arrow` | go to the window that way |
| `super + shift + arrow` | swap with the window that way |
| `super + 1` to `9` | go to a desktop |
| `super + ctrl + 1` to `9` | take this window there |
| `super + Tab` | the last desktop you were on |
| `super + ctrl + m` | one window at a time, or tiled |
| `super + shift + 4` | picture of a selection, saved and copied |
| `super + shift + 3` | picture of the whole screen |
| `super + ctrl + l` | log out |

The shared keys are in [`ubuntu/.sxhkdrc`](../ubuntu/.sxhkdrc), and each machine can add its own. The main laptop also makes `super` work the way a Mac's command key does, for copy, paste, undo and the rest.

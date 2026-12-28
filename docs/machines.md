# The machines

This page covers the kinds of machine this repo runs, what each is for, and what its profile changes.

| Machine | Profile | What it is |
| --- | --- | --- |
| Main laptop | `chase_dellbook` | Ubuntu, for writing code, docked or not |
| Small laptop | `tiny_lappy` | Ubuntu, the same on older hardware |
| Family laptops | | Ubuntu, for people who don't edit dotfiles |
| Children's laptops | | Ubuntu with [the desk](desk.md) in place of an app menu |
| TV box | `htpc` | a couch console, and the house's own servers |
| Server | `vps` | no screen: Minecraft, Claude sessions, backups |
| Work Mac | `workbook_pro` | macOS |

## Laptops

All of them get [the desktop](desktop.md). Their profiles are mostly hardware: a touchpad two drivers fight over, a processor that runs hot, Wi-Fi that dozes between packets. Each fix has its own file, and says what went wrong without it.

A few are worth borrowing:

- **Power saver doesn't stick.** Turned on and forgotten, it holds the processor at its slowest. Plugging in puts the profile back ([`power-profile-ac`](../profiles/chase_dellbook/dot-update.d/power-profile-ac)).
- **The screen locks again on waking**, with a fresh picture sized for whatever monitor is there now ([`relock-on-resume`](../profiles/chase_dellbook/dot-update.d/relock-on-resume)).
- **Stay-awake ends with the day.** The bar's coffee cup keeps the screen on; closing the lid turns it back off ([`caffeine-off-on-resume`](../profiles/chase_dellbook/dot-update.d/caffeine-off-on-resume)).

## The TV box

It has no keyboard, so nothing about it may ever need one. It logs in by itself and opens Steam's Big Picture. A phone can drive it, and a game controller moves the pointer whenever the desktop, rather than a game, is in front.

It also serves the house:

- **Names and ad blocking.** It is the house's DNS. Ads don't resolve, and its services have names like `hub.home`, made from one list so that the name and the address can't disagree.
- **Games.** A handful of browser games, with a page that turns each on and off and can open one to the internet for an evening.
- **AirPlay and DLNA**, for putting a phone's screen or music on the TV.

When it loses Wi-Fi, the whole house loses its names. So it never stops retrying, and a watchdog steps in when the connection claims to be up and isn't.

## The server

A rented machine with no desktop layer at all. It runs:

- the family's [Minecraft server](minecraft.md), which has its memory reserved and first call on the processor
- [paude](https://github.com/fatlard1993/paude), Claude Code sessions that keep running and open from anywhere
- Caddy in front, for HTTPS

World backups go to a disk of their own, so they can never fill the one everything runs on.

## The Mac

macOS keeps its own window manager and bar. The profile adds tiling, the same terminal and shell, Touch ID for `sudo`, and a few dozen system settings from [`macos/macos-config.d`](../macos/macos-config.d), a file for each area.

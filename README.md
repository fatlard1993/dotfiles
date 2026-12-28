# dotfiles

Every machine in the house, set up and kept up to date from one repo: laptops, a TV box, a server, a work Mac. One command takes a fresh install to a working machine, and running it again brings an old one current.

<p align="center"><a href="https://fatlard1993.github.io/dotfiles/"><img src="docs/read-the-docs.svg" alt="Read the docs at fatlard1993.github.io/dotfiles" width="360"></a></p>

![The Ubuntu desktop: a bar with nine desktops, the clock and icon-only status, over three tiled terminals](docs/desktop.png)

## Why

A dotfiles repo usually carries one person's shell from laptop to laptop. This one also has to carry a laptop a small child uses alone, a box under the TV with no keyboard, and a server with no screen, without a fork for each.

So a machine is a **profile**: a folder that says what is different about it. Everything else is shared, and a fix made for one machine reaches the rest the next time they update.

|  | Kept by hand | Here |
| --- | --- | --- |
| A new machine | an afternoon, and a list of what you forgot | one command, then log in again |
| A fix found on one machine | made again on each | committed once, picked up by the next update |
| Why a setting is there | nobody remembers | written beside it, with what broke without it |
| An installer that edits your config | found weeks later | named at the next update |

## What's in it

### One command, any machine

`dot-update <profile>` runs the shared steps, then the operating system's, then the machine's own. Each step checks before it acts, so it is safe to run any time. Some machines run it themselves every morning.

More in [Setting up a machine](docs/setup.md) and [How it fits together](docs/how-it-works.md).

### A desktop that stays out of the way

![The battery menu, dropped from the bar: charge, time left and battery health, then power saver, power settings and charging mode](docs/menu-battery.png)

On Ubuntu, tiled windows under one thin bar. Its icons open menus that show the detail and let you act on it. One launcher, a terminal that drops from the top of the screen into the folder you were working in, and wallpapers you can keep or bin with a keypress.

More in [The desktop](docs/desktop.md).

### A laptop a child can run

![The desk: big picture tiles for games and sites, in place of an app menu](docs/desk.png)

The same desktop with its front door swapped. The launcher becomes a desk of picture tiles, the power button opens four big ones, and four desktops stand in for nine. No reading required.

More in [The desk](docs/desk.md).

### A shell that tells you where you stand

![A terminal: git-survey lists which repos have work to push or commit, and the prompt shows a branch two commits ahead](docs/git-survey.png)

The prompt colors a repository by what it needs: something to commit, something to push, a rebase half done. `git-survey` answers the same for every repository under a folder at once.

More in [The shell](docs/shell.md) and [Scripts](docs/scripts.md).

### Questions about code, answered from the code

![ctx-impact on one function: the files that use it, then what each of those exports in turn](docs/ctx-impact.png)

The `ctx-*` tools say where a thing is defined, what breaks if it changes, what is dead, and what a branch really did. They read the source and git history rather than guess, and print little enough for a person, or Claude, to read in full.

More in [Code tools](docs/code-tools.md).

### A household, not just a laptop

The box under the TV is a couch console, the house's ad-blocking DNS and its game server. The server in a data center runs the family's Minecraft world and long-lived Claude sessions. Both are profiles like any other.

More in [The machines](docs/machines.md) and [Minecraft](docs/minecraft.md).

## Get it

On a fresh Ubuntu or macOS:

```sh
bash -c "$(curl -fsSL https://raw.githubusercontent.com/fatlard1993/dotfiles/main/bootstrap)" bootstrap <profile>
```

These profiles are this household's own machines, and `dot-update` changes a system in earnest: it installs and removes packages, sets your login shell, and lets you use `sudo` without a password. To use it yourself, fork it and [make a profile](docs/setup.md#a-profile-of-your-own). To borrow one piece, the scripts in `bin/` mostly stand alone.

## Learn more

Every page, also as a site at [fatlard1993.github.io/dotfiles](https://fatlard1993.github.io/dotfiles/):

- [Setting up a machine](docs/setup.md): the one command, what it asks, what is left to do by hand, and making a profile.
- [How it fits together](docs/how-it-works.md): the layers, how a machine overrides a shared piece, and what notices drift.
- [The machines](docs/machines.md): what each kind of machine is for, and what its profile changes.
- [The desktop](docs/desktop.md): the bar and its menus, the launcher, terminals, wallpaper, the lock screen, and the keys.
- [The desk](docs/desk.md): the desktop for someone who can't read yet.
- [The shell](docs/shell.md): the prompt, moving around, pickers, and a safer `rm`.
- [Code tools](docs/code-tools.md): the `ctx-*` commands, by the question each answers.
- [Scripts](docs/scripts.md): git, files, images and the rest of `bin/`.
- [Minecraft](docs/minecraft.md): building, testing and releasing a suite of mods, and running the house server.

## Working on the docs

The README and `docs/` are the site, built from `site/` and deployed on each push that changes them. A change to what something does changes its page in the same commit. Link between pages by their `.md` paths, which work on GitHub too.

```sh
cd site && bun install
bun run build         # into site/build
bun run screenshots   # retake the pictures; needs Ubuntu with this desktop installed
```

The pictures are the real config running on a virtual screen, in a sandbox with made-up projects, so nothing of the machine that takes them shows.

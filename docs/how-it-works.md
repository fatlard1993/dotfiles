# How it fits together

This page covers the three layers every machine is made of, how one machine changes a shared piece, and what happens when something else edits a linked file.

## Three layers

| Layer | Where | What goes there |
| --- | --- | --- |
| shared | the top of the repo | what every machine wants: the shell, `bin/`, git, kitty |
| system | [`ubuntu/`](../ubuntu), [`macos/`](../macos) | the desktop, packages and services of one operating system |
| profile | [`profiles/<name>/`](../profiles) | what is true of one machine only |

Something starts in a profile. When a second machine needs it, it moves down a layer.

## An update, step by step

`dot-update` pulls the repo, then runs every file in its `dot-update.d/`, in name order:

1. `0_setup` works out the profile and makes the usual folders.
2. The numbered steps install bun, node and the shell.
3. `3_profile` runs the machine's own `dot-update`, which runs *its* `dot-update.d/`. On an Ubuntu machine the first step there brings in the whole `ubuntu/` layer.
4. The rest link configuration and check for drift.

Each file does one job and is named for it, so what a machine gets is a folder listing. Yours alone goes in `~/.dot-update.d/local`, which the repo never sees.

## Config is linked, not copied

`~/.dotfiles` points at the repo, and config files are links into it. Edit `~/.zshrc` and you have edited the repo; `git diff` shows what you changed.

The exceptions are files root reads at boot. Those are copied into place, so that nothing the system needs to start depends on `/home`.

## Changing a shared piece for one machine

A profile rarely needs a fork of anything. It can:

| To | Put in the profile |
| --- | --- |
| replace what starts with the desktop | a file of the same name in `startup.d/`. An empty one turns that piece off |
| replace the launcher | `bin/launcher` |
| replace one of the bar's menus | `bin/polybar-menu-<name>` |
| add keys, or bind one differently | `.sxhkdrc`, loaded beside the shared one |
| size the bar for its screen | `.bar-dpi` or `.bar-scale`, a number each |
| start with fewer desktops | `.desktop-pool`, a number |
| add shell setup or commands | `.zshrc`, `.zshenv`, `bin/` |

A profile's `bin/` comes last on the `PATH`, so it can add a command but never quietly replace one.

## When something else edits a linked file

Installers like to add lines to `~/.zshrc`. Here that is an edit to a tracked file in the repo.

Each update checks the linked files, and names any that git says have changed:

- `dot-update` lists them and changes nothing.
- `dot-update <profile> --fix` puts them back as committed. That discards your own uncommitted edits to those files too, which is why it is a flag.

## What isn't here

Keys, tokens and anything private are in a separate private repo with the same layout. This one works without it, and several machines never have it.

Machines that only receive updates cannot push. They need no credentials to pull a public repo, and so hold none.

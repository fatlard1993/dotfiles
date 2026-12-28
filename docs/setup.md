# Setting up a machine

This page covers taking a fresh Ubuntu or macOS install to a working machine, what is still done by hand, updating one later, and making a profile of your own.

## The one command

```sh
bash -c "$(curl -fsSL https://raw.githubusercontent.com/fatlard1993/dotfiles/main/bootstrap)" bootstrap <profile>
```

`<profile>` is a folder name under [`profiles/`](../profiles). Leave it off and you are shown the list and asked.

Use `bash -c "$(curl ...)"` as written, not `curl ... | bash`: the pipe takes the terminal's place, and the questions below would have no way to reach you.

`bootstrap`:

1. installs git, zsh and curl (on a Mac it starts the command line tools installer and waits for it)
2. clones this repo to `~/Projects/dotfiles`, or pulls it if it is there
3. runs `dot-update <profile>`

## What it asks

- **Your sudo password**, a few times, until it has added a rule that lets you use `sudo` without one.
- **Your git name and email**, if git does not have them yet.

The rest runs unattended.

## Afterward

On Ubuntu, log out and back in, or restart: the new login shell and group memberships only reach a new session.

On a Mac, some things cannot be scripted, because the system protects them:

- Accessibility and input permissions for the window manager and keyboard tools
- signing in to your Apple ID and apps
- making more desktops, in Mission Control

[`macos/README.md`](../macos/README.md) has the full list, with commands that open the right settings page for each.

## Updating

```sh
dot-update
```

It pulls the repo and runs every step again. A step that finds its work done does nothing, so there is no wrong time to run it. The profile is remembered from the first run.

Machines nobody edits this repo from, such as the TV box and the children's laptops, update themselves around four each morning. One that was asleep catches up when it wakes.

## A profile of your own

Fork the repo first; the profiles here belong to machines you don't have.

1. Copy the nearest one: `cp -r profiles/tiny_lappy profiles/<yours>` for an Ubuntu laptop, `profiles/workbook_pro` for a Mac.
2. Read each file in its `dot-update.d/` and delete what isn't true of your machine. Many are fixes for one model's hardware, and each says which.
3. Point the clone address in `bootstrap` at your fork.
4. Run `./dot-update <yours>` from inside the repo. The first run records the folder it was started from.

[How it fits together](how-it-works.md) explains what each file in a profile does.

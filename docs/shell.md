# The shell

This page covers what zsh does differently here: the prompt, moving between folders, the pickers, running things, and a safer `rm`.

## The prompt

![A terminal: git-survey lists which repos need attention, then the prompt in a repository two commits ahead, and in one with changes](git-survey.png)

The first line is the time, the machine's address and the folder. In a repository there is a second: branch, commit, and the project's version and runtime when it has them.

The branch icon's color says what the repository needs:

| Color | Meaning |
| --- | --- |
| green | nothing |
| yellow | something to commit |
| magenta | something to push |
| red | a rebase is half done |

`+2` beside the branch is two commits to push; `-1` is one to pull. After a command, its exit code (if it failed) and how long it took.

The git line is worked out in the background, so a big repository never holds up your typing.

## Moving around

| Type | To go |
| --- | --- |
| `cd ...` | up two folders; another dot for each one more |
| `cd ...git` | to the top of this repository |
| `cd .` | to the real folder, out of a linked one |
| `cdm` | to a folder picked from the ones you use most, then your projects |

## Pickers

Each opens a list you narrow by typing.

| Type | To pick |
| --- | --- |
| `gco` | a branch to check out, with its log beside it |
| `glog` | a commit to read; `ctrl-y` copies its hash |
| `s-` | a script from `package.json` to run |
| `fkill` | processes to end, several at once |
| `ctrl-t` | a file, from anywhere in the repository |

`gco` with a branch name is plain `git checkout`.

## Running things

- `i` installs a project's packages with bun or npm, whichever it uses. `i!` starts over from nothing, and `ci` installs exactly what's locked.
- Slow commands (`curl`, `rsync`, `brew`, `make` and some others) run behind a spinner. `l!` puts one in front of anything.

## A safer rm

When a script or an agent runs `rm`, rather than a person at the keyboard, the file goes to the trash. A mistake made at speed can be taken back. Your own `rm` is the ordinary one.

## Claude Code

Starting `claude` in a checkout where another session is already working offers a worktree instead, so two sessions never edit the same files unawares.

In kitty, each folder tints its windows a little differently, so two projects side by side don't look alike.

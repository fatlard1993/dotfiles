# Scripts

This page covers the rest of [`bin/`](../bin): git, files, images, and the oddments. The [code tools](code-tools.md) and [Minecraft tools](minecraft.md) have pages of their own.

## Git

`git-survey` looks at every repository under a folder and lists the ones that need something.

| Command | What it does |
| --- | --- |
| `git-survey` | what's uncommitted or unpushed |
| `git-survey -f` | the same, after fetching, so what's behind is right too |
| `git-survey -s` | brings up to date every branch that is only behind. Never merges, rebases or pushes |
| `git-survey -t` | proposes branches, worktrees and stashes to clean up, and asks before touching any |

Smaller ones: `git-up` pulls and shows what came, `git-rm-merged` deletes local branches already merged, `git-find-large-files` finds what is making a repository big.

A few can't be undone. `git-branch-nuke` deletes a branch here and on the remote, `git-permaprune` rewrites history to remove a file, and `git-prune-clean` follows it by **force-pushing every branch**. Read one before running it.

## Files

| Command | What it does |
| --- | --- |
| `fuzz <name> [folder]` | finds a file from roughly its name |
| `freq <pattern>` | counts what a pattern matches, commonest first |
| `file-replace <find> <replace> <files>` | replaces text across files |
| `file-size <path>` | the size of a file or folder |
| `csv-preview <file>` | a CSV in columns, to scroll through |
| `server-http [port]` | serves this folder in the browser |
| `drive-backup`, `drive-image` | copy a whole disk to a file, or a file onto a disk, replacing everything on it |

## Images

- `image-triage` walks a folder of pictures in the terminal, one key each: keep, delete, undo, or file into a pile you've given a key. Deleted ones are moved, so undo is exact.
- `image-shrink <MB> <image>` gets a picture under a size limit, giving up quality first and dimensions second.

## Text

- `fix-prose` tidies pasted text; `prose-paste` does it to the clipboard.
- `chatgptToMarkdown` turns a saved ChatGPT page into Markdown.

## On the Ubuntu desktop

These are in [`ubuntu/bin`](../ubuntu/bin), and mostly sit behind a key or the bar:

- `screenshot` takes the screen or a selection, saves it, and copies it.
- `text-ripper` reads the text out of part of the screen.
- `slideshow` shows a folder of photos full screen, shuffled. Run it again to stop.
- `thermal-health` tells a computer that is hot because it's working from one that can't get its heat out.

# Code tools

This page covers the `ctx-*` commands in `bin/`: what each answers, how to read a review, and what they need.

They exist to answer one question each about a codebase, from its source and its history. The output is short on purpose. They were built so that Claude could ask instead of reading whole files, and turn out to suit people for the same reason.

![ctx-orient on an unfamiliar project: runtime, size, what changes most, where it starts, and its health](ctx-orient.png)

## By question

| Question | Command |
| --- | --- |
| I've just landed here, what is this? | `ctx-orient` |
| How healthy is it? | `ctx-health` |
| Where is this defined? | `ctx-where <symbol>` |
| Who calls it? | `ctx-refs <symbol>` |
| What breaks if I change it? | `ctx-impact <symbol>` |
| All three, and how it got this way? | `ctx-symbol <symbol>` |
| What does this module offer? | `ctx-api <module>` |
| What is nobody using? | `ctx-dead` |
| What environment variables does it read? | `ctx-env-scan` |
| Which files are both tangled and often changed? | `ctx-hotspots` |
| What have I changed? | `ctx-diff` |
| What did this branch change, and what looks wrong? | `ctx-mr-review` |
| Where in *my* code did this crash? | `ctx-stack`, with the trace piped in |

![ctx-impact on one function: the files that use it, then what each of those exports in turn](ctx-impact.png)

## Tests

- `ctx-test` runs the project's tests. A pass is one line; a failure is its name, place and error.
- `ctx-mutate <file>` breaks the code in small ways and reports each break the tests didn't notice.
- `ctx-test-gen <file>` drafts tests from the types.

## Changing code

- `ctx-codemod <from> <to> <path>` rewrites by structure rather than text, so formatting doesn't matter.
- `ctx-fix <preset> <path>` applies a named fix for a common problem.
- `ctx-scaffold <file>` starts a file in the style of the ones around it.
- `ctx-migration <file> --from <library>` compares behavior before and after moving off a library.

## Reading less

- `ctx-file <file>` shows a file's outline; add a range for those lines.
- `ctx-trim` cuts piped output to its errors and structure.
- `json-shape` and `yaml-shape` show a file's keys and types without its values.

## What they need

Most read TypeScript and JavaScript. The searches use ripgrep and ast-grep, which the [`Brewfile`](../Brewfile) installs. Several parse with `ts-morph`, from this repo's `package.json`.

They point at places to look. A function that looks unused may be called by name from somewhere they can't see, and a likely duplicate may be deliberate.

[`claude-context.md`](../claude-context.md) is the same list in the form Claude is given it.

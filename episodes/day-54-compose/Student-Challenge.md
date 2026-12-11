# Day 54 student challenge

## Task

Prove application data remains after containers are recreated with the same Compose project and volume.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Both services become healthy.
- A saved record remains after down/up.
- The persistence test never uses down -v.

## Hints

1. Read both service definitions and their network names.
2. Run down without -v, recreate the stack, and retrieve the record.
3. Using localhost as the database host from inside the API container.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

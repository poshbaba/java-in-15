# Day 49 student challenge

## Task

Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Registered application remains after restart.
- Duplicate name returns 409.
- Health checks include a database query.

## Hints

1. Trace request DTO → service → repository → entity/table.
2. Restart the application using the same database and retrieve the saved record.
3. Using create-drop schema settings and then expecting rows to survive shutdown.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

# Day 47 student challenge

## Task

Return code CONFLICT for duplicate-name failures while preserving the other response contracts.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Missing resource is 404 with NOT_FOUND.
- Malformed/invalid input is 400 with INVALID_REQUEST.
- Duplicate is 409 with CONFLICT.

## Hints

1. Request an unknown application and inspect NOT_FOUND.
2. Register a duplicate and give its 409 response a stable CONFLICT code.
3. Catching every Exception and returning 200, which hides failure from the client.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

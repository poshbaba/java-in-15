# Day 39 student challenge

## Task

Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- GET /health remains 200 with UP.
- GET /welcome is 200 with the exact welcome message.
- No database or deployment operation is invoked.

## Hints

1. Read the annotations and map GET /health to health().
2. Request a missing route, then add /welcome in the solution.
3. Running curl before the application has started, or requesting an unmapped path.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

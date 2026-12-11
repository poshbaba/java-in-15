# Day 43 student challenge

## Task

POST a second application with distinct supplied values and verify a 201 response containing those values.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Response status is 201.
- The submitted values appear in the returned summary.
- The exercise does not claim that GET lookup or persistence is available.

## Hints

1. Inspect the Registration record and matching JSON fields.
2. Change the name and count and inspect the returned summary.
3. Confusing a successful JSON-to-Java conversion with business validation.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

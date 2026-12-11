# Day 42 student challenge

## Task

Implement the environment filter while retaining unfiltered listing when the query parameter is absent.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- QA returns booking-api only.
- STG returns [].
- An unknown id remains 404.

## Hints

1. Request application 1 and an unknown identifier.
2. Add the environment condition and compare QA with unmatched STG.
3. Returning 404 for every empty filtered collection.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

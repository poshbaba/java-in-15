# Day 33 student challenge

## Task

Use a Set of application names to accept the first booking-api registration and report the second as a duplicate.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- First registration returns true.
- Duplicate registration returns false.
- No second booking-api membership entry appears.

## Hints

1. Predict the application list and unique environment set.
2. Compare replacing a map entry with testing the boolean returned by Set.add.
3. Assuming Map.put rejects an existing key; it replaces the value.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

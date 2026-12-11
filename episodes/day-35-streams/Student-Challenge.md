# Day 35 student challenge

## Task

Collect only names of healthy PROD applications. Keep the source collection unchanged.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Selected names are [booking-api].
- Original size remains 3.
- An unmatched environment yields an empty list.

## Hints

1. Identify the source list, intermediate filters, and terminal toList.
2. Test a filter that matches nothing and distinguish an empty result from an exception.
3. Expecting filter to mutate the original list or expecting a pipeline without a terminal operation to produce the result.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

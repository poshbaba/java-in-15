# Day 45 student challenge

## Task

Place duplicate detection in ApplicationService and reject BOOKING-API after booking-api has been registered.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- First registration returns 201.
- Canonical duplicate returns 409.
- Listing and id lookup retain the original record.

## Hints

1. Trace controller → ApplicationService → in-memory inventory.
2. Attempt the uppercase equivalent of an existing name and add duplicate detection.
3. Checking duplicates only in the controller or silently replacing an existing entry.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

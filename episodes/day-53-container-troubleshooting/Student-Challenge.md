# Day 53 student challenge

## Task

Repair 8081:8081 to 8081:8080 and document why the request now succeeds.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- The broken example terminates with a nonzero exit.
- The solution returns UP on host 8081.
- No database volume is deleted.

## Hints

1. Run or trace the labeled broken mapping.
2. Fix the destination port and repeat the same health request.
3. Changing the host URL without checking which destination port is published.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

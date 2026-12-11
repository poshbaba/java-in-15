# Day 37 student challenge

## Task

Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Approved decision uses INFO.
- Review decision uses WARN.
- Values appear through placeholders; no secret values are logged.

## Hints

1. Inspect both logging dependencies and identify the runtime provider.
2. Add the blocked review message using warn and placeholders.
3. Adding only slf4j-api and assuming it includes a logging implementation.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

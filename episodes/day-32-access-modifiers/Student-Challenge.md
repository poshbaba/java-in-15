# Day 32 student challenge

## Task

Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- The helper is private.
- The public deploy method still compiles and prints Deploying booking-api.
- The separate negative-access check fails compilation.

## Hints

1. Locate Main and DeploymentService in different source packages.
2. Attempt a separate direct helper call, read the access error, then remove that deliberate invalid call.
3. Making the whole service package-private also blocks Main from referring to its type.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

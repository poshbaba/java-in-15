# Day 44 student challenge

## Task

Restore the constraints so valid input is accepted and each supplied invalid input is rejected.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Valid registration returns 201.
- Blank name and zero total return 400.
- Healthy count greater than total returns 400.

## Hints

1. Compare the DTO components with a valid request.
2. Send blank-name, zero-total and healthy-greater-than-total requests.
3. Adding annotations without Valid on the controller parameter.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

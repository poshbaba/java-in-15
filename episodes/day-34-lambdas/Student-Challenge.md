# Day 34 student challenge

## Task

Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- booking-api produces false.
- payment-api produces true.
- Use String.equals for the environment comparison.

## Hints

1. Read Predicate<Application> and identify the input and boolean result.
2. Replace the health condition with an environment comparison.
3. Using assignment or String reference comparison where a boolean content comparison is required.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

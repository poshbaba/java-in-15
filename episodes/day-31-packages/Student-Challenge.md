# Day 31 student challenge

## Task

Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Environment.java has the matching package declaration.
- Main imports the enum rather than duplicating it.
- Console output remains booking-api -> QA.

## Hints

1. Trace Main → Application → SummaryService and predict booking-api -> QA.
2. Compile the Maven project and run Main; compare the output before and after the move.
3. A directory move without changing the package declaration leaves the source organization inconsistent.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

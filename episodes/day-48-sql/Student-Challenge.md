# Day 48 student challenge

## Task

Select only QA applications after the same setup and update statements.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Only booking-api | QA | 20 | 19 is printed.
- Duplicate primary keys are rejected.
- Zero totals and healthy counts above total are rejected.

## Hints

1. Inspect the table constraints before inserting rows.
2. Add WHERE environment=QA and verify the narrower result.
3. Running the DROP TABLE exercise against a database that contains real work.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

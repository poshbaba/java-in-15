# Day 50 student challenge

## Task

Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- All five contracted endpoints work.
- Only Approved produces SUCCESS.
- Application and deployment results remain in PostgreSQL.
- Invalid and missing inputs preserve their error contracts.

## Hints

1. Register booking-api with 19 healthy replicas out of 20.
2. Repeat with 17 and 15 healthy replicas and verify blocked decisions.
3. Interpreting a persisted SUCCESS simulation as a real cloud deployment.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

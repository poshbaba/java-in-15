# Day 40 student challenge

## Task

Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Response is valid JSON with all five summary fields.
- Replica values are numeric.
- Health endpoint continues to work.

## Hints

1. Request /application and inspect the starter JSON.
2. Compare String and integer values in the response.
3. Building a JSON-looking String by hand instead of returning structured data.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

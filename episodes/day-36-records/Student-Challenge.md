# Day 36 student challenge

## Task

Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Use a record declaration with the three named components.
- Output includes booking-api: SUCCESS.
- Record equality is checked using equal component values.

## Hints

1. Compare the record declaration with the earlier model boilerplate.
2. Create and print a deployment result from existing summary values.
3. Assuming a record is automatically suitable as a JPA entity; the persistence lesson uses a separate entity class.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

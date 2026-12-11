# Day 51 student challenge

## Task

Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Host 8081 reaches container 8080.
- GET /health returns UP.
- Stopping the API container does not delete the database fixture.

## Hints

1. Inspect the prepared image and startup command.
2. Reach the same container port through another host port.
3. Expecting EXPOSE to publish a host port automatically.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

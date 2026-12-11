# Day 52 student challenge

## Task

Build the checkpoint image and verify the health route using the supplied runtime configuration.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Tests succeed before docker build.
- The image contains the JAR and compiled probe.
- The non-root Java process starts and health returns UP.

## Hints

1. Package the tested checkpoint and locate the JAR.
2. Run it against the prepared PostgreSQL fixture and inspect health.
3. Copying target/*.jar when multiple JARs exist, or building from the wrong directory.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

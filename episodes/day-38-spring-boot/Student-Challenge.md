# Day 38 student challenge

## Task

Change the name to build-with-posh-solution and verify the application context reports that value.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Maven tests pass.
- The configured name matches the solution value.
- The application starts without needing a database.

## Hints

1. Locate the Boot parent, Java 21 setting and web dependency in pom.xml.
2. Change spring.application.name and restart to verify configuration.
3. Expecting a custom page or /health endpoint before defining a controller.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

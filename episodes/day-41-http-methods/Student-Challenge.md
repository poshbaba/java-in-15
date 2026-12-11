# Day 41 student challenge

## Task

Create a request/status worksheet for retrieval, creation, replacement and deletion; verify it against the prepared handlers.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Each method has the correct supplied status.
- DELETE 204 is recorded as an empty body.
- The worksheet identifies that no resource persistence is implemented here.

## Hints

1. Send GET, POST, PUT and DELETE to /examples/application.
2. Explain why the DELETE response has no body.
3. Assuming a method name alone guarantees the server implements the corresponding stored behavior.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

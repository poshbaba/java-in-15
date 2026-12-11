# Day 56 student challenge

## Task

Publish a second version with a new immutable tag and record both identifiers.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Each tag identifies an uploaded image.
- A sha256 digest is recorded.
- Reusing an immutable tag is treated as an error rather than overwritten.

## Hints

1. Read the repository URI from the lab stack outputs.
2. Record the returned digest and compare a second distinct version.
3. Confusing the AWS account registry hostname with the repository URI including its path.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

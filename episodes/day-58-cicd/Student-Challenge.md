# Day 58 student challenge

## Task

Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- No deployment follows failed tests.
- An unsuccessful health/revision check fails the release.
- Artifact identity reaches the deployment stage.

## Hints

1. Trace the ordered stages in pipeline.json.
2. Explain how commit, workflow run and image digest identify the release.
3. Treating automation as proof of correctness without a meaningful verification gate.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

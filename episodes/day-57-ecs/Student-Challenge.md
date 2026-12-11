# Day 57 student challenge

## Task

Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Desired task count is one.
- The selected definition is the intended new revision.
- Container health is HEALTHY.
- The trusted workstation can verify the API.

## Hints

1. Inspect the existing task definition and image digest.
2. Verify selected revision and container health, then call the API from the trusted workstation.
3. Reporting success after services-stable when ECS actually rolled back.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

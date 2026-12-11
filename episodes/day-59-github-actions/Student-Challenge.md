# Day 59 student challenge

## Task

Demonstrate one failed build caused by a test and one passing build after correction.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- The failure is caused by an intentional assertion, not missing setup.
- The repaired build passes.
- No AWS credentials are required for this CI job.

## Hints

1. Read workflow events, permissions and job steps.
2. Commit a temporary failing assertion on a branch and inspect the workflow result, then repair it.
3. Storing the workflow outside .github/workflows and expecting GitHub to discover it.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

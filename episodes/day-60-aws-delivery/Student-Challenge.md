# Day 60 student challenge

## Task

Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- OIDC trust is restricted to the intended repository and lab environment.
- Tests finish before publication.
- Running revision and digest match the intended release.
- Rollback evidence and cleanup status are recorded.

## Hints

1. Configure lab environment variables from stack outputs and protect main/environment access.
2. Verify the service, record evidence and rehearse a rollback to the saved revision.
3. Reporting a green deployment job without checking which revision is actually running.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

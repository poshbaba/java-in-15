# Day 55 student challenge

## Task

Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- API ingress is a trusted /32.
- RDS is not public and accepts only task-group traffic.
- Initial desired count is zero.
- Retained database snapshots and ECR images are included in cleanup planning.

## Hints

1. Trace workstation → API task → private RDS access.
2. Review costs, prerequisite OIDC provider, output names and deletion behavior.
3. Granting the runtime application the delivery role or exposing PostgreSQL to the Internet.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

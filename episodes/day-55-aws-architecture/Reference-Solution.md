# Day 55 reference solution

## Required result

Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization.

## Walkthrough

1. Trace workstation → API task → private RDS access.
2. Locate image, execution role, task role and delivery role separately.
3. Review costs, prerequisite OIDC provider, output names and deletion behavior.

## Acceptance checklist

- API ingress is a trusted /32.
- RDS is not public and accepts only task-group traffic.
- Initial desired count is zero.
- Retained database snapshots and ECR images are included in cleanup planning.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Granting the runtime application the delivery role or exposing PostgreSQL to the Internet.

## Scope

A scoped, single-instance teaching lab. No high availability or production-readiness promise.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

## Worked exercise

[Architecture-Review.md](solution/Architecture-Review.md)

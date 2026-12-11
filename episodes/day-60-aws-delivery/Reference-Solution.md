# Day 60 reference solution

## Required result

Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan.

## Walkthrough

1. Configure lab environment variables from stack outputs and protect main/environment access.
2. Run the manual workflow and trace tests → ECR digest → ECS revision.
3. Verify the service, record evidence and rehearse a rollback to the saved revision.

## Acceptance checklist

- OIDC trust is restricted to the intended repository and lab environment.
- Tests finish before publication.
- Running revision and digest match the intended release.
- Rollback evidence and cleanup status are recorded.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Reporting a green deployment job without checking which revision is actually running.

## Scope

Completion means a verified course lab, not a production platform or Kubernetes deployment.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

## Worked exercise

[Release-Record.md](solution/Release-Record.md)

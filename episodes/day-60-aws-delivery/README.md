# Day 60 — Automated Java Delivery to AWS

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Automated Java Delivery to AWS in 15 Minutes | Day 60  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Deliver a tested image using OIDC and verify or roll back the service.
- Configure lab environment variables from stack outputs and protect main/environment access.
- Run the manual workflow and trace tests → ECR digest → ECS revision.
- Verify the service, record evidence and rehearse a rollback to the saved revision.

## Prerequisites and continuity

Previous lesson: **Build and Test Java with GitHub Actions**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Completion means a verified course lab, not a production platform or Kubernetes deployment.

## Detailed episode breakdown

| Section | Planned time | Purpose |
|---|---|---|
| Hook | 00:00–00:30 | Show the concrete result |
| Concept | 00:30–03:00 | Explain the named concept |
| Demonstration | 03:00–09:00 | Execute or trace the supplied demo |
| Guided challenge | 09:00–12:00 | Explain the task and hints; invite the viewer to pause |
| Solution | 12:00–14:00 | Compare behavior with acceptance criteria |
| Recap and closing | 14:00–15:00 | Recap, Build with Posh closing, and next lesson |

These are recording targets. No audio duration, synchronized deck or rendered video is claimed at this written stage.

## Lesson explanation

The final workflow connects the verified code to controlled AWS delivery. It runs manually from main and uses the lab environment. OIDC obtains temporary AWS credentials through the scoped role; no long-lived access key is placed in the repository.

A unique commit/run/attempt tag avoids collisions in the immutable ECR repository. The script tests before publishing, resolves the digest, registers a task revision and verifies exact revision plus health. The prior definition is saved in the workflow summary. Rollback selects that known revision and must be followed by health verification. The API still simulates business deployments; the pipeline deploys the course API itself.

## Demonstration walkthrough

1. Configure lab environment variables from stack outputs and protect main/environment access.
2. Run the manual workflow and trace tests → ECR digest → ECS revision.
3. Verify the service, record evidence and rehearse a rollback to the saved revision.

## Run or inspect

```sh
# Read ../../../AWS-LAB.md before any AWS command.
# These examples require an authorized, configured AWS lab.
# No cloud operation was executed during package creation.
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

Manual main-branch delivery assumes the lab role via OIDC, verifies tests before push, deploys a digest and verifies task revision and health. Live workflow execution is not claimed.


## Student challenge

Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan.

- OIDC trust is restricted to the intended repository and lab environment.
- Tests finish before publication.
- Running revision and digest match the intended release.
- Rollback evidence and cleanup status are recorded.

## Common mistake

Reporting a green deployment job without checking which revision is actually running.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Course completion and independent extension**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/aws-delivery.yml](demo/aws-delivery.yml)
- [solution/aws-delivery.yml](solution/aws-delivery.yml)

## References

- [Primary documentation](https://docs.github.com/en/actions/how-tos/secure-your-work/security-harden-deployments/oidc-in-aws)
- [Shared reference list](../../REFERENCES.md)

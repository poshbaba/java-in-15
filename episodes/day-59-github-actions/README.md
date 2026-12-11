# Day 59 — Build and Test Java with GitHub Actions

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Build and Test Java with GitHub Actions in 15 Minutes | Day 59  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Automate tests and packaging and demonstrate a blocked build.
- Read workflow events, permissions and job steps.
- Run the equivalent Maven command locally.
- Commit a temporary failing assertion on a branch and inspect the workflow result, then repair it.

## Prerequisites and continuity

Previous lesson: **CI/CD Pipeline Design**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Java CI only. AWS permissions and deployment are confined to Day 60.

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

GitHub Actions runs a workflow in response to repository events. The Java verification workflow has read-only repository permissions, checks out source, selects Java 21, and runs Maven clean verify. Pull requests can execute tests without receiving AWS deployment credentials.

The workflow belongs in .github/workflows when the package root is placed in a repository. Its action references are pinned to verified commits. The challenge introduces an intentional test assertion failure and observes a nonzero Maven result. Undo the deliberate change before submitting the passing version.

## Demonstration walkthrough

1. Read workflow events, permissions and job steps.
2. Run the equivalent Maven command locally.
3. Commit a temporary failing assertion on a branch and inspect the workflow result, then repair it.

## Run or inspect

```sh
# Read ../../../AWS-LAB.md before any AWS command.
# These examples require an authorized, configured AWS lab.
# No cloud operation was executed during package creation.
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

A passing test suite yields a successful build. An intentional assertion failure produces a nonzero Maven exit and prevents packaging success.


## Student challenge

Demonstrate one failed build caused by a test and one passing build after correction.

- The failure is caused by an intentional assertion, not missing setup.
- The repaired build passes.
- No AWS credentials are required for this CI job.

## Common mistake

Storing the workflow outside .github/workflows and expecting GitHub to discover it.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Automated Java Delivery to AWS**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/java-ci.yml](demo/java-ci.yml)
- [solution/java-ci.yml](solution/java-ci.yml)

## References

- [Primary documentation](https://docs.github.com/en/actions/how-tos/secure-your-work/security-harden-deployments/oidc-in-aws)
- [Shared reference list](../../REFERENCES.md)

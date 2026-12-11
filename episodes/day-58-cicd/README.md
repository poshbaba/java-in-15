# Day 58 — CI/CD Pipeline Design

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** CI/CD Pipeline Design in 15 Minutes | Day 58  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Trace verification gates and artifact identity through delivery.
- Trace the ordered stages in pipeline.json.
- Insert a simulated failure before publication and stop later stages.
- Explain how commit, workflow run and image digest identify the release.

## Prerequisites and continuity

Previous lesson: **Run Java on Amazon ECS**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Pipeline design only. Actual GitHub execution begins with the next lesson.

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

A delivery pipeline has ordered stages and explicit failure gates. Tests verify behavior, packaging creates the application artifact, image building packages the runtime, publication records the image in ECR, and deployment selects it for ECS. Verification then checks the running result.

The same release identity must connect the tested commit and deployed image. Rebuilding unrelated source or deploying a mutable latest tag breaks that chain. The supplied pipeline description makes its order and stop-on-failure policy explicit. A local offline check can validate the policy, but it cannot prove a remote workflow has executed.

## Demonstration walkthrough

1. Trace the ordered stages in pipeline.json.
2. Insert a simulated failure before publication and stop later stages.
3. Explain how commit, workflow run and image digest identify the release.

## Run or inspect

```sh
# Read ../../../AWS-LAB.md before any AWS command.
# These examples require an authorized, configured AWS lab.
# No cloud operation was executed during package creation.
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

A failed stage stops later stages. The exact image digest identifies the release.


## Student challenge

Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check.

- No deployment follows failed tests.
- An unsuccessful health/revision check fails the release.
- Artifact identity reaches the deployment stage.

## Common mistake

Treating automation as proof of correctness without a meaningful verification gate.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Build and Test Java with GitHub Actions**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/pipeline.json](demo/pipeline.json)
- [solution/pipeline.json](solution/pipeline.json)

## References

- [Primary documentation](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/getting-started-fargate.html)
- [Shared reference list](../../REFERENCES.md)

# Day 57 — Run Java on Amazon ECS

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Run Java on Amazon ECS in 15 Minutes | Day 57  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Deploy and verify the image in ECS Fargate.
- Inspect the existing task definition and image digest.
- Deploy a new revision to the prepared lab service.
- Verify selected revision and container health, then call the API from the trusted workstation.

## Prerequisites and continuity

Previous lesson: **Publish an Image to Amazon ECR**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Manual controlled delivery only. Pipeline automation follows on Days 58–60.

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

An ECS task definition describes the container, resources, roles, secrets and health command. A service maintains a desired task count using that definition. Publishing an ECR image alone does not tell the service to run it.

The deployment script reads the current definition, replaces the api image with the selected digest, registers a new revision and updates the service. After the stability wait it checks the exact revision and HEALTHY status. This matters because a circuit-breaker rollback can leave a stable service running the old revision. A stability wait alone is insufficient proof of a successful release.

## Demonstration walkthrough

1. Inspect the existing task definition and image digest.
2. Deploy a new revision to the prepared lab service.
3. Verify selected revision and container health, then call the API from the trusted workstation.

## Run or inspect

```sh
# Read ../../../AWS-LAB.md before any AWS command.
# These examples require an authorized, configured AWS lab.
# No cloud operation was executed during package creation.
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

The service uses the exact new task revision and reports HEALTHY. A stable-but-rolled-back service is a failure.


## Student challenge

Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback.

- Desired task count is one.
- The selected definition is the intended new revision.
- Container health is HEALTHY.
- The trusted workstation can verify the API.

## Common mistake

Reporting success after services-stable when ECS actually rolled back.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**CI/CD Pipeline Design**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/run.sh](demo/run.sh)
- [solution/run.sh](solution/run.sh)

## References

- [Primary documentation](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/getting-started-fargate.html)
- [Shared reference list](../../REFERENCES.md)

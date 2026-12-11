# Day 56 — Publish an Image to Amazon ECR

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Publish an Image to Amazon ECR in 15 Minutes | Day 56  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Publish and identify a versioned container image.
- Read the repository URI from the lab stack outputs.
- Set a new version tag and run the publication script.
- Record the returned digest and compare a second distinct version.

## Prerequisites and continuity

Previous lesson: **AWS Deployment Architecture**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Image publication only. No service update occurs in this lesson.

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

A registry image tag helps humans name a build, while a digest identifies its content. The lab repository uses immutable tags so a published version cannot silently point to a replacement. Build for the same CPU architecture as the task definition.

The push script obtains a short-lived ECR login token through the AWS CLI, verifies the application, builds the image, pushes its new version tag and reads the resulting digest. It does not create the repository or deploy a service; those responsibilities belong to the prerequisite lab and ECS lesson.

## Demonstration walkthrough

1. Read the repository URI from the lab stack outputs.
2. Set a new version tag and run the publication script.
3. Record the returned digest and compare a second distinct version.

## Run or inspect

```sh
# Read ../../../AWS-LAB.md before any AWS command.
# These examples require an authorized, configured AWS lab.
# No cloud operation was executed during package creation.
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

ECR reports a sha256 image digest for the new immutable tag. Account, region and digest vary.


## Student challenge

Publish a second version with a new immutable tag and record both identifiers.

- Each tag identifies an uploaded image.
- A sha256 digest is recorded.
- Reusing an immutable tag is treated as an error rather than overwritten.

## Common mistake

Confusing the AWS account registry hostname with the repository URI including its path.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Run Java on Amazon ECS**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/run.sh](demo/run.sh)
- [solution/run.sh](solution/run.sh)

## References

- [Primary documentation](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/getting-started-fargate.html)
- [Shared reference list](../../REFERENCES.md)

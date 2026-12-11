# Day 55 — AWS Deployment Architecture

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** AWS Deployment Architecture in 15 Minutes | Day 55  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Explain the scoped course lab before provisioning it.
- Trace workstation → API task → private RDS access.
- Locate image, execution role, task role and delivery role separately.
- Review costs, prerequisite OIDC provider, output names and deletion behavior.

## Prerequisites and continuity

Previous lesson: **Docker Compose and PostgreSQL**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** A scoped, single-instance teaching lab. No high availability or production-readiness promise.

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

The AWS lab separates image storage, application compute, database storage and delivery identity. ECR stores images. ECS Fargate runs the API task. RDS PostgreSQL stores records. Security groups allow the API only from a trusted workstation range and database traffic only from the task security group.

The supplied CloudFormation template is an explicit prerequisite lab, not an invisible setup step. It starts with zero API tasks until an image exists. RDS credentials are generated and managed through Secrets Manager. The task receives them at launch. A separate delivery role trusts the selected GitHub repository and lab environment through OIDC.

## Demonstration walkthrough

1. Trace workstation → API task → private RDS access.
2. Locate image, execution role, task role and delivery role separately.
3. Review costs, prerequisite OIDC provider, output names and deletion behavior.

## Run or inspect

```sh
# Read ../../../AWS-LAB.md before any AWS command.
# These examples require an authorized, configured AWS lab.
# No cloud operation was executed during package creation.
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

Template review identifies one trusted API ingress, private RDS access, managed credentials, zero initial tasks, scoped OIDC delivery, logs and retained deletion snapshots. This is a lab template, not an executed stack.


## Student challenge

Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization.

- API ingress is a trusted /32.
- RDS is not public and accepts only task-group traffic.
- Initial desired count is zero.
- Retained database snapshots and ECR images are included in cleanup planning.

## Common mistake

Granting the runtime application the delivery role or exposing PostgreSQL to the Internet.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Publish an Image to Amazon ECR**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/aws-lab.json](demo/aws-lab.json)
- [solution/aws-lab.json](solution/aws-lab.json)

## References

- [Primary documentation](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/getting-started-fargate.html)
- [Shared reference list](../../REFERENCES.md)

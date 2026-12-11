# Day 43 — Reading JSON Request Bodies

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Reading JSON Request Bodies in 15 Minutes | Day 43  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Bind an incoming JSON request to a Java record.
- Inspect the Registration record and matching JSON fields.
- POST the sample with Content-Type application/json.
- Change the name and count and inspect the returned summary.

## Prerequisites and continuity

Previous lesson: **Path Variables and Query Parameters**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Transport binding only. Validation begins on Day 44; storage behavior follows.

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

RequestBody binds incoming JSON to a Java input object. The client must send the expected content type and valid JSON syntax. The record component names define the request fields. The handler uses those values when constructing the response.

This lesson returns a created summary but does not persist it. The local counter allocates a demonstration identifier. Validation constraints are deliberately absent so the next lesson has a clear purpose: JSON binding alone does not establish that a supplied name or count is acceptable.

## Demonstration walkthrough

1. Inspect the Registration record and matching JSON fields.
2. POST the sample with Content-Type application/json.
3. Change the name and count and inspect the returned summary.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

POST /applications with the sample JSON -> 201 and a summary containing the supplied values. No persistence claim.

## Student challenge

POST a second application with distinct supplied values and verify a 201 response containing those values.

- Response status is 201.
- The submitted values appear in the returned summary.
- The exercise does not claim that GET lookup or persistence is available.

## Common mistake

Confusing a successful JSON-to-Java conversion with business validation.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Request DTOs and Validation**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApplicationController.java](demo/src/main/java/com/buildwithposh/ApplicationController.java)
- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/main/java/com/buildwithposh/Registration.java](demo/src/main/java/com/buildwithposh/Registration.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApplicationController.java](solution/src/main/java/com/buildwithposh/ApplicationController.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/Registration.java](solution/src/main/java/com/buildwithposh/Registration.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

# Day 47 — Consistent API Error Responses

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Consistent API Error Responses in 15 Minutes | Day 47  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Return predictable JSON for expected API failures.
- Request an unknown application and inspect NOT_FOUND.
- Submit malformed JSON and inspect INVALID_REQUEST.
- Register a duplicate and give its 409 response a stable CONFLICT code.

## Prerequisites and continuity

Previous lesson: **Constructor Dependency Injection**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Expected API failures only. Do not expose stack traces or database internals in response messages.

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

Consistent API errors let clients inspect a stable code and message instead of parsing framework stack traces. RestControllerAdvice translates expected exceptions into HTTP responses. Missing resources, invalid requests and duplicate names remain distinct cases.

The demo already formats not-found and invalid-input responses. Its non-404 expected error uses a generic ERROR code. The challenge names the duplicate response CONFLICT while preserving status 409. A malformed JSON body and a validation failure both receive INVALID_REQUEST without exposing internal implementation details.

## Demonstration walkthrough

1. Request an unknown application and inspect NOT_FOUND.
2. Submit malformed JSON and inspect INVALID_REQUEST.
3. Register a duplicate and give its 409 response a stable CONFLICT code.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

404 NOT_FOUND; 400 INVALID_REQUEST; solution duplicate -> 409 CONFLICT.

## Student challenge

Return code CONFLICT for duplicate-name failures while preserving the other response contracts.

- Missing resource is 404 with NOT_FOUND.
- Malformed/invalid input is 400 with INVALID_REQUEST.
- Duplicate is 409 with CONFLICT.

## Common mistake

Catching every Exception and returning 200, which hides failure from the client.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**SQL with PostgreSQL**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApiErrors.java](demo/src/main/java/com/buildwithposh/ApiErrors.java)
- [demo/src/main/java/com/buildwithposh/ApplicationController.java](demo/src/main/java/com/buildwithposh/ApplicationController.java)
- [demo/src/main/java/com/buildwithposh/ApplicationService.java](demo/src/main/java/com/buildwithposh/ApplicationService.java)
- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/main/java/com/buildwithposh/Registration.java](demo/src/main/java/com/buildwithposh/Registration.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApiErrors.java](solution/src/main/java/com/buildwithposh/ApiErrors.java)
- [solution/src/main/java/com/buildwithposh/ApplicationController.java](solution/src/main/java/com/buildwithposh/ApplicationController.java)
- [solution/src/main/java/com/buildwithposh/ApplicationService.java](solution/src/main/java/com/buildwithposh/ApplicationService.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/Registration.java](solution/src/main/java/com/buildwithposh/Registration.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

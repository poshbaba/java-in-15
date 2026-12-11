# Day 41 — HTTP Methods and Status Codes

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** HTTP Methods and Status Codes in 15 Minutes | Day 41  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Choose HTTP methods and response statuses.
- Send GET, POST, PUT and DELETE to /examples/application.
- Record the observed statuses 200, 201, 200 and 204.
- Explain why the DELETE response has no body.

## Prerequisites and continuity

Previous lesson: **Returning JSON from Spring Boot**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** No full CRUD implementation. Required capstone endpoints remain the five endpoints in the contract.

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

HTTP method and status together express the meaning of a request. GET retrieves, POST creates, PUT replaces a representation, and DELETE removes it. A 201 response represents successful creation. A 204 response intentionally has no response body.

The supplied example handlers use fixed messages so you can focus on requests and statuses. They are not a stored CRUD system. Call each prepared handler and inspect the status before reading the message. A successful DELETE with an empty body is expected, not a missing JSON document.

## Demonstration walkthrough

1. Send GET, POST, PUT and DELETE to /examples/application.
2. Record the observed statuses 200, 201, 200 and 204.
3. Explain why the DELETE response has no body.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

GET -> 200; POST -> 201; PUT -> 200; DELETE -> 204 with an empty body.

## Student challenge

Create a request/status worksheet for retrieval, creation, replacement and deletion; verify it against the prepared handlers.

- Each method has the correct supplied status.
- DELETE 204 is recorded as an empty body.
- The worksheet identifies that no resource persistence is implemented here.

## Common mistake

Assuming a method name alone guarantees the server implements the corresponding stored behavior.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Path Variables and Query Parameters**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/main/java/com/buildwithposh/HttpExamples.java](demo/src/main/java/com/buildwithposh/HttpExamples.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/HttpExamples.java](solution/src/main/java/com/buildwithposh/HttpExamples.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

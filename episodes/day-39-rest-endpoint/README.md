# Day 39 — Your First REST Endpoint

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Your First REST Endpoint in 15 Minutes | Day 39  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Map a GET request to a controller method.
- Read the annotations and map GET /health to health().
- Call the running server with curl and inspect status and body.
- Request a missing route, then add /welcome in the solution.

## Prerequisites and continuity

Previous lesson: **Your First Spring Boot Application**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** String responses only. JSON response structure begins on Day 40.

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

A controller maps an incoming request to a Java method. RestController writes the method result into the response body. GetMapping("/health") selects the GET method and the /health path. The returned String UP is the teaching response.

The HTTP status and body are separate observations. A successful request returns 200 and UP. A different path does not automatically select this method. This endpoint is a simple lesson health response; it is not Spring Boot Actuator or proof that every downstream dependency is healthy.

## Demonstration walkthrough

1. Read the annotations and map GET /health to health().
2. Call the running server with curl and inspect status and body.
3. Request a missing route, then add /welcome in the solution.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

GET /health -> 200, body UP; solution GET /welcome -> 200 with the course welcome message.

## Student challenge

Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh.

- GET /health remains 200 with UP.
- GET /welcome is 200 with the exact welcome message.
- No database or deployment operation is invoked.

## Common mistake

Running curl before the application has started, or requesting an unmapped path.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Returning JSON from Spring Boot**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

# Day 40 — Returning JSON from Spring Boot

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Returning JSON from Spring Boot in 15 Minutes | Day 40  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Return structured application data.
- Request /application and inspect the starter JSON.
- Replace the name-only response with ApplicationSummary.
- Compare String and integer values in the response.

## Prerequisites and continuity

Previous lesson: **Your First REST Endpoint**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Serialization only. Incoming JSON and persistence follow later.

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

Returning a Java object from a REST controller lets the framework serialize its data to JSON. The response property names come from the object's components. JSON numbers remain numbers; the displayed text is no longer one concatenated console sentence.

The starter returns a name-only map. The solution returns ApplicationSummary with id, name, environment, totalReplicas and healthyReplicas. Inspect the actual response keys and values rather than relying on property order. These values are prepared demonstration data and are not loaded from persistent storage.

## Demonstration walkthrough

1. Request /application and inspect the starter JSON.
2. Replace the name-only response with ApplicationSummary.
3. Compare String and integer values in the response.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

GET /application -> 200 JSON; solution contains id, name, environment, totalReplicas, healthyReplicas.

## Student challenge

Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record.

- Response is valid JSON with all five summary fields.
- Replica values are numeric.
- Health endpoint continues to work.

## Common mistake

Building a JSON-looking String by hand instead of returning structured data.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**HTTP Methods and Status Codes**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/main/java/com/buildwithposh/SummaryController.java](demo/src/main/java/com/buildwithposh/SummaryController.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/SummaryController.java](solution/src/main/java/com/buildwithposh/SummaryController.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

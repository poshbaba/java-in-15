# Day 42 — Path Variables and Query Parameters

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Path Variables and Query Parameters in 15 Minutes | Day 42  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Read an identifier and filter a resource collection.
- Request application 1 and an unknown identifier.
- Request the full application collection.
- Add the environment condition and compare QA with unmatched STG.

## Prerequisites and continuity

Previous lesson: **HTTP Methods and Status Codes**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** A prepared in-memory inventory only; registration and persistent state are not introduced here.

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

A path variable identifies a particular resource. A query parameter can narrow a collection request without changing the resource path. Applications/{id} retrieves one identifier; applications?environment=QA asks for matching collection entries.

The supplied inventory has booking-api in QA and payment-api in DEV. A missing identifier returns 404. A filter matching no entries returns 200 with an empty list. Those outcomes have different meanings: an empty collection is a successful search, while an absent requested resource is not found.

## Demonstration walkthrough

1. Request application 1 and an unknown identifier.
2. Request the full application collection.
3. Add the environment condition and compare QA with unmatched STG.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

GET /applications/1 -> 200; /999 -> 404; solution QA filter selects booking-api; STG -> [].

## Student challenge

Implement the environment filter while retaining unfiltered listing when the query parameter is absent.

- QA returns booking-api only.
- STG returns [].
- An unknown id remains 404.

## Common mistake

Returning 404 for every empty filtered collection.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Reading JSON Request Bodies**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApplicationController.java](demo/src/main/java/com/buildwithposh/ApplicationController.java)
- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApplicationController.java](solution/src/main/java/com/buildwithposh/ApplicationController.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

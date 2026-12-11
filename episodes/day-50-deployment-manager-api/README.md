# Day 50 — Deployment Manager REST API

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Deployment Manager REST API in 15 Minutes | Day 50  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Integrate a persistent application and simulated deployment API.
- Register booking-api with 19 healthy replicas out of 20.
- Create and retrieve its deployment result.
- Repeat with 17 and 15 healthy replicas and verify blocked decisions.

## Prerequisites and continuity

Previous lesson: **Persisting Data with Spring Data JPA**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** The full API is a controlled teaching checkpoint; authentication and production readiness are outside this course.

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

The capstone combines boundary validation, service behavior, consistent errors and PostgreSQL persistence. Register an application, retrieve it, then submit a deployment simulation that references its identifier. The result itself is persisted and can be retrieved by deployment id.

Health at or above 95 is Approved and produces SUCCESS. Health from 80 to below 95 requires review and remains BLOCKED. Lower health is Rejected and BLOCKED. The API records a deterministic simulation; it does not contact ECS or provision a service. Environment filtering reuses Day 42 and remains available through the persistent service.

## Demonstration walkthrough

1. Register booking-api with 19 healthy replicas out of 20.
2. Create and retrieve its deployment result.
3. Repeat with 17 and 15 healthy replicas and verify blocked decisions.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

19/20 -> Approved/SUCCESS; 17/20 -> Review required/BLOCKED; 15/20 -> Rejected/BLOCKED. Results can be retrieved by id.

## Student challenge

Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases.

- All five contracted endpoints work.
- Only Approved produces SUCCESS.
- Application and deployment results remain in PostgreSQL.
- Invalid and missing inputs preserve their error contracts.

## Common mistake

Interpreting a persisted SUCCESS simulation as a real cloud deployment.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Docker Fundamentals**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApiErrors.java](demo/src/main/java/com/buildwithposh/ApiErrors.java)
- [demo/src/main/java/com/buildwithposh/ApplicationController.java](demo/src/main/java/com/buildwithposh/ApplicationController.java)
- [demo/src/main/java/com/buildwithposh/ApplicationEntity.java](demo/src/main/java/com/buildwithposh/ApplicationEntity.java)
- [demo/src/main/java/com/buildwithposh/ApplicationRepository.java](demo/src/main/java/com/buildwithposh/ApplicationRepository.java)
- [demo/src/main/java/com/buildwithposh/ApplicationService.java](demo/src/main/java/com/buildwithposh/ApplicationService.java)
- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/DeploymentController.java](demo/src/main/java/com/buildwithposh/DeploymentController.java)
- [demo/src/main/java/com/buildwithposh/DeploymentEntity.java](demo/src/main/java/com/buildwithposh/DeploymentEntity.java)
- [demo/src/main/java/com/buildwithposh/DeploymentRepository.java](demo/src/main/java/com/buildwithposh/DeploymentRepository.java)
- [demo/src/main/java/com/buildwithposh/DeploymentSummary.java](demo/src/main/java/com/buildwithposh/DeploymentSummary.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/main/java/com/buildwithposh/Registration.java](demo/src/main/java/com/buildwithposh/Registration.java)
- [demo/src/main/resources/schema.sql](demo/src/main/resources/schema.sql)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApiErrors.java](solution/src/main/java/com/buildwithposh/ApiErrors.java)
- [solution/src/main/java/com/buildwithposh/ApplicationController.java](solution/src/main/java/com/buildwithposh/ApplicationController.java)
- [solution/src/main/java/com/buildwithposh/ApplicationEntity.java](solution/src/main/java/com/buildwithposh/ApplicationEntity.java)
- [solution/src/main/java/com/buildwithposh/ApplicationRepository.java](solution/src/main/java/com/buildwithposh/ApplicationRepository.java)
- [solution/src/main/java/com/buildwithposh/ApplicationService.java](solution/src/main/java/com/buildwithposh/ApplicationService.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/DeploymentController.java](solution/src/main/java/com/buildwithposh/DeploymentController.java)
- [solution/src/main/java/com/buildwithposh/DeploymentEntity.java](solution/src/main/java/com/buildwithposh/DeploymentEntity.java)
- [solution/src/main/java/com/buildwithposh/DeploymentRepository.java](solution/src/main/java/com/buildwithposh/DeploymentRepository.java)
- [solution/src/main/java/com/buildwithposh/DeploymentSummary.java](solution/src/main/java/com/buildwithposh/DeploymentSummary.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/Registration.java](solution/src/main/java/com/buildwithposh/Registration.java)
- [solution/src/main/resources/schema.sql](solution/src/main/resources/schema.sql)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

# Day 49 — Persisting Data with Spring Data JPA

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Persisting Data with Spring Data JPA in 15 Minutes | Day 49  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Save and retrieve application records across restarts.
- Trace request DTO → service → repository → entity/table.
- Register an application and verify its row.
- Restart the application using the same database and retrieve the saved record.

## Prerequisites and continuity

Previous lesson: **SQL with PostgreSQL**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** JPA basics and persistence only. Query optimization, migrations and production database administration are deferred.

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

JPA maps an entity to a relational table, while a repository exposes storage operations. The entity is a normal class with a generated identifier and a protected no-argument constructor. It is separate from the request DTO and response record.

The application uses PostgreSQL and a supplied schema with a unique name constraint and valid-count checks. Hibernate validates the mapping instead of dropping and recreating the schema. Tests start real PostgreSQL and a fresh application context to verify records survive an application restart. Restarting the application is different from deleting the database.

## Demonstration walkthrough

1. Trace request DTO → service → repository → entity/table.
2. Register an application and verify its row.
3. Restart the application using the same database and retrieve the saved record.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

Registration -> 201; saved data remains after fresh application startup against the same PostgreSQL instance.

## Student challenge

Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected.

- Registered application remains after restart.
- Duplicate name returns 409.
- Health checks include a database query.

## Common mistake

Using create-drop schema settings and then expecting rows to survive shutdown.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Deployment Manager REST API**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApiErrors.java](demo/src/main/java/com/buildwithposh/ApiErrors.java)
- [demo/src/main/java/com/buildwithposh/ApplicationController.java](demo/src/main/java/com/buildwithposh/ApplicationController.java)
- [demo/src/main/java/com/buildwithposh/ApplicationEntity.java](demo/src/main/java/com/buildwithposh/ApplicationEntity.java)
- [demo/src/main/java/com/buildwithposh/ApplicationRepository.java](demo/src/main/java/com/buildwithposh/ApplicationRepository.java)
- [demo/src/main/java/com/buildwithposh/ApplicationService.java](demo/src/main/java/com/buildwithposh/ApplicationService.java)
- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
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
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/Registration.java](solution/src/main/java/com/buildwithposh/Registration.java)
- [solution/src/main/resources/schema.sql](solution/src/main/resources/schema.sql)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)

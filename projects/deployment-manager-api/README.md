# Deployment Manager API checkpoint

This is the Day 50 solution supplied as the common application for Days 51–60. It uses Java 21, Spring Boot 4.2.0 and PostgreSQL. Full lesson explanation: [Day 50](../../episodes/day-50-deployment-manager-api/README.md).

```sh
mvn clean verify
```

Tests start temporary real PostgreSQL 17.9. A manual run requires DB_URL, DB_USER and DB_PASSWORD for the disposable database; see [setup](../../SETUP.md). Run `mvn spring-boot:run` after configuring it.

Five routes: GET /applications, GET /applications/{id}, POST /applications, POST /deployments, GET /deployments/{id}. GET /health checks database access and returns UP or a 503 DOWN response. The deployment endpoint records a simulation; ECS delivery is performed by the separate lab scripts.

The Docker build script compiles labs/HealthProbe.java and copies its class into probe/ before building. Run it from the package root with `bash scripts/build-image.sh`. Docker execution was not performed during written-package authoring.

# Day 54 — Docker Compose and PostgreSQL

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Docker Compose and PostgreSQL in 15 Minutes | Day 54  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Run the API and a persistent database together.
- Read both service definitions and their network names.
- Start the stack and register an application.
- Run down without -v, recreate the stack, and retrieve the record.

## Prerequisites and continuity

Previous lesson: **Running and Debugging Containers**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Local multi-container operation only. AWS networking begins on Day 55.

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

Compose names a group of services and their configuration. The API reaches PostgreSQL by the database service name on the Compose network, not by localhost. A health-based dependency waits for database readiness; application health verifies that a database query can succeed.

PostgreSQL data lives in a named volume rather than the API container filesystem. Bringing containers down and recreating them preserves the volume unless it is explicitly removed. The lesson binds the API to the local workstation only. Environment variables provide the disposable lab password without committing it.

## Demonstration walkthrough

1. Read both service definitions and their network names.
2. Start the stack and register an application.
3. Run down without -v, recreate the stack, and retrieve the record.

## Run or inspect

```sh
# From the package root; Docker must already be running.
export DB_PASSWORD="$(openssl rand -hex 24)"
bash scripts/build-image.sh
bash episodes/day-54-compose/demo/run.sh
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

Both services become healthy. GET /health returns UP. Registration followed by `docker compose ... down` (without -v) and `up -d --wait` retains data. `down -v` intentionally destroys the lab volume and is not part of the persistence test.


## Student challenge

Prove application data remains after containers are recreated with the same Compose project and volume.

- Both services become healthy.
- A saved record remains after down/up.
- The persistence test never uses down -v.

## Common mistake

Using localhost as the database host from inside the API container.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**AWS Deployment Architecture**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/run.sh](demo/run.sh)
- [solution/run.sh](solution/run.sh)

## References

- [Primary documentation](https://docs.docker.com/get-started/)
- [Shared reference list](../../REFERENCES.md)

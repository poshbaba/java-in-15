# Day 48 — SQL with PostgreSQL

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** SQL with PostgreSQL in 15 Minutes | Day 48  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Create and query relational application data.
- Inspect the table constraints before inserting rows.
- Run the demo and observe the updated payment count.
- Add WHERE environment=QA and verify the narrower result.

## Prerequisites and continuity

Previous lesson: **Consistent API Error Responses**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Use only the supplied disposable table/database. Database installation is prerequisite setup.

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

PostgreSQL stores structured rows in tables. A primary key identifies a row, NOT NULL requires a value, and CHECK constraints reject invalid counts. SQL statements explicitly create, insert, update, select and delete data.

The script uses a disposable table named course_sql_applications. It inserts booking and payment, updates payment's healthy count, and selects a deterministic order. The solution adds an environment predicate. The Java launcher executes the SQL through JDBC; the lesson explains the SQL rather than treating JDBC setup as a new framework topic.

## Demonstration walkthrough

1. Inspect the table constraints before inserting rows.
2. Run the demo and observe the updated payment count.
3. Add WHERE environment=QA and verify the narrower result.

## Run or inspect

```sh
cd demo
mvn clean test
# For an external disposable database, set DB_URL, DB_USER and DB_PASSWORD first.
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

booking-api | QA | 20 | 19
payment-api | DEV | 20 | 18


## Student challenge

Select only QA applications after the same setup and update statements.

- Only booking-api | QA | 20 | 19 is printed.
- Duplicate primary keys are rejected.
- Zero totals and healthy counts above total are rejected.

## Common mistake

Running the DROP TABLE exercise against a database that contains real work.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Persisting Data with Spring Data JPA**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/lesson.sql](demo/lesson.sql)
- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/test/java/SqlTest.java](demo/src/test/java/SqlTest.java)
- [solution/lesson.sql](solution/lesson.sql)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/test/java/SqlTest.java](solution/src/test/java/SqlTest.java)

## References

- [Primary documentation](https://www.postgresql.org/docs/17/)
- [Shared reference list](../../REFERENCES.md)

# Setup and reproducible runs — Days 31–60

## Versions

- Java 21 JDK (javac and java must both report 21).
- Apache Maven 3.9.11 used for verification; a compatible Maven 3.9 installation can run the projects.
- Spring Boot 4.2.0, pinned in each backend POM and compiled/tested with Java 21.
- JUnit 5.11.4 in the plain Java projects; Boot manages its own test dependencies.
- SLF4J API/provider 2.0.17 for Day 37.
- PostgreSQL 17.9 for the executed database tests; the temporary server is supplied by Zonky embedded-postgres 2.2.3 with binaries BOM 17.9.0.
- PostgreSQL 17 container image for the Docker labs. The live image pull/run has not been verified here.
- RDS PostgreSQL 17.9 in the supplied AWS template; confirm regional availability before provisioning.
- Docker Engine/Desktop with Compose v2, curl, bash, Python 3 and AWS CLI v2 for later labs. No Docker daemon was available during package creation.

The test PostgreSQL server is a real temporary database process, not an H2 substitute. Tests require first-run dependency downloads and permission to launch local processes/listeners. Run as a normal user, not root. Linux CI uses the supplied platform binaries.

Run the shell examples in Bash (`bash`) so the password prompt and script syntax are consistent across platforms.

## Independent Java projects

From any episode demo/ or solution/ containing pom.xml:

```sh
mvn clean test
```

Days 31–37 and 48 launch their main class with:

```sh
mvn -q exec:java -Dexec.mainClass=Main
```

Days 38–47 and 49–50 launch the server with:

```sh
mvn spring-boot:run
```

Days 49–50 need PostgreSQL for a manual server run. Their tests start a disposable PostgreSQL instance automatically. Stop a running application with Ctrl+C before starting another example on port 8080, or set PORT to another free port.

## Manual PostgreSQL prerequisite

Install and start PostgreSQL 17 using its official platform instructions. Use an administrator session to create a dedicated, disposable course role/database:

```sql
CREATE ROLE course LOGIN;
\password course
CREATE DATABASE deploymentdb OWNER course;
```

The password command prompts interactively; do not commit the chosen password. Set these in the shell used for the course application:

```sh
export DB_URL='jdbc:postgresql://localhost:5432/deploymentdb'
export DB_USER='course'
read -r -s -p 'Disposable course DB password: ' DB_PASSWORD; printf '
'
export DB_PASSWORD
```

Use a dedicated disposable database. Day 48 intentionally recreates only its named course_sql_applications table. Days 49–50 initialize the supplied schema if absent and validate mappings; they do not use create-drop. A database restart is not the same as deleting its data directory.

## Docker lab prerequisites

From this package's root, with Docker already running:

```sh
export DB_PASSWORD="$(openssl rand -hex 24)"
bash scripts/build-image.sh
bash scripts/prepare-docker-lab.sh
```

Keep the same password for the life of the prepared database volume. PostgreSQL does not change an existing database password merely because a new POSTGRES_PASSWORD value is supplied to a recreated container. If the shell is lost, recover the value securely or intentionally reset only the disposable lab after deciding to discard its data.

Days 51–53 use this instructor-prepared image/database so that building and Compose are not hidden prerequisites. Day 52 explains the image build. Day 54 replaces the fixture with the documented Compose project and a separate Compose volume. Stop earlier API containers before using host port 8080.

The image and PostgreSQL image tags are teaching baselines, not immutable release guarantees. Before actual media recording/release, pull the intended images, resolve their digests and record a scan/review. AWS delivery itself selects the application image by digest.

## GitHub workflows

Use this package root as the repository root, or preserve its relative projects/, scripts/ and labs/ paths. Copy workflows/java-ci.yml into .github/workflows/java-ci.yml for Day 59. Copy workflows/aws-delivery.yml into .github/workflows/aws-delivery.yml only when undertaking the authorized Day 60 lab.

The workflows are files only; no workflow was installed in your real repository or run on GitHub during this task. Configure the lab environment and variables described in AWS-LAB.md before delivery.

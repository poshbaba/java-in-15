# Primary references

These support the teaching material. Commands and dependencies are pinned where supplied, but cloud account/region availability must still be checked before a live lab.

- Java 21 API: https://docs.oracle.com/en/java/javase/21/docs/api/
- Java language specification: https://docs.oracle.com/javase/specs/jls/se21/html/index.html
- Maven getting started: https://maven.apache.org/guides/getting-started/
- SLF4J manual: https://www.slf4j.org/manual.html
- Spring Boot 4.2 reference: https://docs.spring.io/spring-boot/4.2/reference/
- Spring Boot system requirements: https://docs.spring.io/spring-boot/system-requirements.html
- PostgreSQL 17 manual: https://www.postgresql.org/docs/17/
- PostgreSQL test harness: https://github.com/zonkyio/embedded-postgres
- Docker documentation: https://docs.docker.com/get-started/
- Compose networking: https://docs.docker.com/compose/how-tos/networking/
- ECS Fargate guide: https://docs.aws.amazon.com/AmazonECS/latest/developerguide/getting-started-fargate.html
- RDS PostgreSQL versions: https://docs.aws.amazon.com/AmazonRDS/latest/PostgreSQLReleaseNotes/postgresql-versions.html
- AWS Pricing Calculator: https://calculator.aws/
- GitHub OIDC for AWS: https://docs.github.com/en/actions/how-tos/secure-your-work/security-harden-deployments/oidc-in-aws
- GitHub ECS deployment guide: https://docs.github.com/en/actions/how-tos/deploy/deploy-to-third-party-platforms/amazon-elastic-container-service

The workflow files use immutable commits resolved from the official actions/checkout v6, actions/setup-java v5 and aws-actions/configure-aws-credentials v5 references during authoring. The action files were not run on GitHub.

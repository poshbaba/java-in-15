# Worked pipeline failure table

| Failure | Last attempted stage | Stages that must not execute | Result |
|---|---|---|---|
| Assertion fails | Test | Package, image build, push, deploy, release verification | Failed build |
| JAR packaging fails | Package | Image build, push, deploy | Failed build |
| Docker build fails | Build image | Push and deploy | Failed build |
| Registry push fails | Push ECR | Deploy ECS | Failed publication |
| ECS update/stability fails | Deploy ECS | Do not report success | Failed deployment; inspect or roll back |
| ECS selected the previous revision | Verify revision | Do not report new release success | Failed release even if service is stable |
| New revision is unhealthy | Verify health | Do not report success | Failed release; use a verified rollback target |

Commit + workflow run identify the build; ECR digest identifies the exact image. The remote task must select that digest through the intended task-definition revision.

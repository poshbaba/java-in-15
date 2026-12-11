# Worked architecture review

```mermaid
flowchart LR
  W[Trusted workstation /32] -->|8080| A[ECS Fargate API]
  A -->|5432, private endpoint| D[RDS PostgreSQL]
  G[GitHub lab environment] -->|OIDC| R[Delivery role]
  R --> E[ECR image]
  R --> S[ECS service update]
  E --> A
  X[Execution role] --> M[Managed database secret]
  M -->|Injected at task launch| A
  A --> L[CloudWatch Logs]
```

- Runtime task role: no delivery policy.
- Execution role: image/log permissions and access to the specific RDS secret.
- Delivery role: repository/environment-scoped OIDC trust and course ECR/ECS operations.
- Database security group: only API security-group traffic on 5432.
- Initial desired task count: zero until a real application image is published.
- Billable even before an API task runs: RDS instance/storage, secret storage and potentially logs/snapshots. Running tasks and their public IPv4 add charges.
- Cleanup is incomplete while retained RDS snapshots or course ECR images remain unintentionally.
- Existing OIDC provider is an account prerequisite and must not be deleted as course cleanup.

This review is configuration evidence, not evidence of a deployed account.

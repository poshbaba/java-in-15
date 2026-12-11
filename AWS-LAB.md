# AWS course lab — Days 55–60

**Status:** Supplied configuration and commands; offline-validated, not provisioned or executed. Creating resources requires an authorized AWS account and incurs charges.

## Architecture

The CloudFormation template labs/aws-lab.json supplies an isolated VPC, Internet gateway, two subnets across Availability Zones, an API security group restricted to a trusted workstation IPv4 /32, and a database security group accepting PostgreSQL traffic only from the API security group. RDS is explicitly not public even though the teaching subnet route tables reach the Internet gateway.

ECR stores immutable image tags. ECS Fargate runs one Linux x86-64 API task after an image has been published. The initial desired count is zero. The task has a public IP for registry/logging connectivity; only the trusted workstation can reach its API port. This lab has no public load balancer or TLS termination and must not receive sensitive or production data.

RDS PostgreSQL credentials are generated in Secrets Manager and injected by the execution role. The runtime task role has no delivery permissions. The application uses the course database owner to initialize its teaching schema; this is intentionally limited to an isolated lab. A production system needs a separately managed application DB role and migrations.

The separate GitHub delivery role trusts an existing GitHub OIDC provider and exactly repo:OWNER/REPOSITORY:environment:lab. GitHub environment branch restrictions and approvals are account/repository configuration prerequisites; the template cannot establish those settings on GitHub.

## Before provisioning

1. Select an authorized standard commercial AWS region with at least two Availability Zones and available Fargate/RDS capacity.
2. Review the entire template, IAM statements, billable resources and cleanup behavior.
3. Obtain the existing GitHub OIDC provider ARN in that account. If absent, an authorized account administrator must configure it using the official OIDC guide; this task did not create it.
4. Set the exact owner/repository to be trusted and a real workstation IPv4 /32. Never use 0.0.0.0/0. Confirm the selected database version is orderable in the chosen region.
5. Estimate charges with the AWS Pricing Calculator using the worksheet below. Do not assume a free tier.

```sh
aws rds describe-db-engine-versions --region "$AWS_REGION" --engine postgres --engine-version 17.9 --query 'DBEngineVersions[].EngineVersion'
aws cloudformation validate-template --template-body file://labs/aws-lab.json --region "$AWS_REGION"
```

An empty version result, missing account permission, unsupported instance class or quota requires resolution before provisioning. Offline linting cannot establish account-level availability.

## Cost worksheet

Use the region's live prices before the lab: RDS db.t4g.micro hours + 20 GiB storage + backup/snapshot storage; Fargate 0.5 vCPU/1 GiB task hours; public IPv4 hours; ECR image storage; CloudWatch Logs ingestion/storage; Secrets Manager secret storage/API calls; and data transfer. Desired count zero avoids application task charges initially but does not stop RDS, storage, secrets or retained snapshots from incurring charges. Record the intended lab duration and resulting estimate with the execution evidence. No account-specific price quote or spending authorization was obtained here.

## Create the reviewed lab

Set AWS_REGION, OIDC_PROVIDER_ARN, GITHUB_REPOSITORY (owner/repo), and TRUSTED_CIDR (your workstation /32). Then, only with account authorization:

```sh
aws cloudformation deploy --region "$AWS_REGION" --stack-name build-with-posh-course   --template-file labs/aws-lab.json --capabilities CAPABILITY_IAM   --parameter-overrides TrustedCidr="$TRUSTED_CIDR" GitHubRepository="$GITHUB_REPOSITORY" OidcProviderArn="$OIDC_PROVIDER_ARN"
aws cloudformation describe-stacks --region "$AWS_REGION" --stack-name build-with-posh-course --query 'Stacks[0].Outputs'
```

## ECR publication and manual ECS release

Populate ECR_REPOSITORY_URI, ECS_CLUSTER and ECS_SERVICE (ServiceName) from stack outputs. Set a new IMAGE_VERSION for every publication. The repository rejects overwritten tags.

```sh
bash scripts/push-ecr.sh
bash scripts/deploy-ecs.sh
```

The deployment script verifies both the intended revision and container HEALTHY status. A healthy service running the previous revision is not a successful new release. The container health probe calls /health, which queries PostgreSQL in the checkpoint API.

For manual HTTP verification, find the running task's network interface with `aws ecs describe-tasks`, inspect its public IP with `aws ec2 describe-network-interfaces`, and call port 8080 from the authorized workstation. That IP can change on replacement; it is not a permanent service address. The GitHub runner does not widen the ingress rule or assume it can reach the workstation-only API. It checks ECS revision and container health instead.

## GitHub Actions setup

Create the lab environment through an authorized repository administrator. Restrict it to main and apply review requirements appropriate to the account. Set these environment variables:

- AWS_REGION
- AWS_ROLE_ARN (DeliveryRoleArn output)
- ECR_REPOSITORY_URI
- ECS_CLUSTER (ClusterName output)
- ECS_SERVICE (ServiceName output)

Install the supplied Day 59 CI file and Day 60 delivery file in .github/workflows. CI has no AWS credentials. Delivery is workflow_dispatch only and has a main-branch condition. OIDC uses temporary credentials. No static AWS access-key secret is requested.

## Rollback

A rollback target must be a previously verified working revision with an image that still exists in ECR. The first zero-task bootstrap definition is not a valid application rollback target. Perform an initial working release before rehearsing an update/rollback. The ECR lifecycle policy retains only recent images; check availability before selecting an older target.

```sh
export PREVIOUS_TASK_DEFINITION='the previously verified task-definition ARN'
bash scripts/rollback-ecs.sh
```

The script verifies revision and container health. Repeat workstation API checks and record the result. Application rollback does not roll back database schema/data; only compatible course changes are supported by this exercise.

## Cleanup

1. Record any results you need, then scale the course service to zero.
2. Inspect and explicitly remove images from only the course ECR repository when you no longer need rollback. A nonempty repository prevents normal stack deletion.
3. Delete only the reviewed course CloudFormation stack and wait for completion.
4. The template retains a final RDS snapshot by design. Inspect, retain or explicitly delete it separately; a retained snapshot continues to incur storage charges.
5. Confirm the course task/service, DB instance, ECR repository, log group, secret and network resources are removed or intentionally retained. Check the billing view for residual resources.
6. Do not remove an existing shared GitHub OIDC provider; it was an account prerequisite, not created by this lab.

Local Docker cleanup: remove only the course API containers, course-postgres fixture and course network when finished. Keep volumes for persistence exercises. Deleting course-pgdata or running Compose down -v discards lab data and requires a deliberate decision. No cleanup commands were executed against an AWS account during package creation.

## Evidence to retain after a live run

Commit, workflow run, Maven result, image tag and digest, old/new task-definition ARNs, exact running revision, health status, workstation request results, rollback result, and cleanup/cost status. Do not store passwords, tokens or secret values in evidence.

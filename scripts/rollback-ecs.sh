#!/usr/bin/env bash
set -euo pipefail
: "${AWS_REGION:?}" "${ECS_CLUSTER:?}" "${ECS_SERVICE:?}" "${PREVIOUS_TASK_DEFINITION:?Use the saved ARN from the successful prior release}"
aws ecs update-service --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --service "$ECS_SERVICE" --task-definition "$PREVIOUS_TASK_DEFINITION" >/dev/null
aws ecs wait services-stable --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --services "$ECS_SERVICE"
actual=$(aws ecs describe-services --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --services "$ECS_SERVICE" --query 'services[0].taskDefinition' --output text)
[[ "$actual" == "$PREVIOUS_TASK_DEFINITION" ]] || { echo 'Rollback revision mismatch' >&2;exit 1; }
task=$(aws ecs list-tasks --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --service-name "$ECS_SERVICE" --query 'taskArns[0]' --output text)
health=$(aws ecs describe-tasks --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --tasks "$task" --query 'tasks[0].healthStatus' --output text)
[[ "$health" == HEALTHY ]] || { echo 'Rollback task is not healthy' >&2;exit 1; }
echo "Rollback revision and health verified: $actual"

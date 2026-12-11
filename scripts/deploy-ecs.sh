#!/usr/bin/env bash
set -euo pipefail
: "${AWS_REGION:?}" "${ECS_CLUSTER:?}" "${ECS_SERVICE:?}" "${ECR_REPOSITORY_URI:?}" "${IMAGE_VERSION:?}"
root=$(cd "$(dirname "$0")/.." && pwd)
work=$(mktemp -d);trap 'rm -rf "$work"' EXIT
previous=$(aws ecs describe-services --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --services "$ECS_SERVICE" --query 'services[0].taskDefinition' --output text)
[[ "$previous" != None && -n "$previous" ]] || { echo 'Service not found' >&2;exit 1; }
printf '%s\n' "$previous" > "$root/previous-task-definition.txt"
aws ecs describe-task-definition --region "$AWS_REGION" --task-definition "$previous" --query taskDefinition > "$work/current.json"
digest=$(aws ecr describe-images --region "$AWS_REGION" --repository-name "${ECR_REPOSITORY_URI#*/}" --image-ids imageTag="$IMAGE_VERSION" --query 'imageDetails[0].imageDigest' --output text)
[[ "$digest" == sha256:* ]] || { echo 'No image digest found' >&2;exit 1; }
python3 "$root/scripts/render-task.py" "$work/current.json" "$ECR_REPOSITORY_URI@$digest" "$work/next.json"
next=$(aws ecs register-task-definition --region "$AWS_REGION" --cli-input-json "file://$work/next.json" --query 'taskDefinition.taskDefinitionArn' --output text)
aws ecs update-service --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --service "$ECS_SERVICE" --task-definition "$next" --desired-count 1 >/dev/null
aws ecs wait services-stable --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --services "$ECS_SERVICE"
# A stable service might have rolled back. Verify the exact revision and container health.
actual=$(aws ecs describe-services --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --services "$ECS_SERVICE" --query 'services[0].taskDefinition' --output text)
[[ "$actual" == "$next" ]] || { echo 'ECS rolled back or selected another revision' >&2;exit 1; }
task=$(aws ecs list-tasks --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --service-name "$ECS_SERVICE" --query 'taskArns[0]' --output text)
health=$(aws ecs describe-tasks --region "$AWS_REGION" --cluster "$ECS_CLUSTER" --tasks "$task" --query 'tasks[0].healthStatus' --output text)
[[ "$health" == HEALTHY ]] || { echo 'New task is not healthy' >&2;exit 1; }
printf 'Verified task revision: %s\nImage digest: %s\n' "$next" "$digest"

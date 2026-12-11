#!/usr/bin/env bash
set -euo pipefail
: "${AWS_REGION:?Set AWS_REGION}" "${ECR_REPOSITORY_URI:?Set URI from the lab stack output}" "${IMAGE_VERSION:?Set a new immutable tag}"
[[ "$ECR_REPOSITORY_URI" =~ ^[0-9]{12}\.dkr\.ecr\.[a-z0-9-]+\.amazonaws\.com/[a-z0-9._/-]+$ ]] || { echo 'Use the standard AWS lab ECR URI' >&2;exit 1; }
registry=${ECR_REPOSITORY_URI%%/*}
aws ecr get-login-password --region "$AWS_REGION" | docker login --username AWS --password-stdin "$registry"
IMAGE_TAG="$ECR_REPOSITORY_URI:$IMAGE_VERSION" "$(dirname "$0")/build-image.sh"
docker push "$ECR_REPOSITORY_URI:$IMAGE_VERSION"
aws ecr describe-images --region "$AWS_REGION" --repository-name "${ECR_REPOSITORY_URI#*/}" --image-ids imageTag="$IMAGE_VERSION" --query 'imageDetails[0].imageDigest' --output text

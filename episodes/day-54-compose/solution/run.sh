#!/usr/bin/env bash
set -euo pipefail
root=$(cd "$(dirname "$0")/../../.." && pwd)
: "${DB_PASSWORD:?Set a disposable local database password}"
docker compose -p course-java -f "$root/labs/compose.yaml" up -d --wait --wait-timeout 180
curl --fail --silent http://127.0.0.1:8080/health
printf '\n'

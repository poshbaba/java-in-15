#!/usr/bin/env bash
set -euo pipefail
root=$(cd "$(dirname "$0")/../../.." && pwd)
: "${DB_PASSWORD:?Use the same disposable password as this Compose volume}"
compose=(docker compose -p course-java -f "$root/labs/compose.yaml")
"${compose[@]}" up -d --wait --wait-timeout 180
name="persist-$(date +%s)"
created=$(curl --fail --silent -H 'Content-Type: application/json' -d "{\"name\":\"$name\",\"environment\":\"QA\",\"totalReplicas\":20,\"healthyReplicas\":19}" http://127.0.0.1:8080/applications)
id=$(printf '%s' "$created" | python3 -c 'import json,sys;print(json.load(sys.stdin)["id"])')
"${compose[@]}" down
"${compose[@]}" up -d --wait --wait-timeout 180
saved=$(curl --fail --silent "http://127.0.0.1:8080/applications/$id")
printf '%s' "$saved" | python3 -c 'import json,sys;d=json.load(sys.stdin);assert d["environment"]=="QA" and d["healthyReplicas"]==19;print("Saved registration survived container recreation")'

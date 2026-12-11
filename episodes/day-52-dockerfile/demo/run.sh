#!/usr/bin/env bash
set -euo pipefail
: "${DB_PASSWORD:?Set the same password used by prepare-docker-lab.sh}"
: "${IMAGE_TAG:=build-with-posh/deployment-manager:lesson}"
name="course-day-52-${RANDOM}"
trap 'docker rm -f "$name" >/dev/null 2>&1 || true' EXIT
docker run -d --name "$name" --network course-java -p 127.0.0.1:8080:8080 -e DB_URL=jdbc:postgresql://course-postgres:5432/deploymentdb -e DB_USER=course -e DB_PASSWORD="$DB_PASSWORD" "$IMAGE_TAG" >/dev/null
for attempt in {1..60};do
 if curl --fail --silent --max-time 2 http://127.0.0.1:8080/health;then printf '\n';docker logs "$name" --tail 5;exit 0;fi
 sleep 1
done
docker logs "$name" --tail 20 >&2
echo 'No successful host health response; inspect both sides of the port mapping' >&2
exit 1

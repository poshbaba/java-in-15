#!/usr/bin/env bash
set -euo pipefail
: "${DB_PASSWORD:?Set a disposable local database password}"
# Instructor fixture for Days 51–53; Compose is explained in Day 54.
docker network inspect course-java >/dev/null 2>&1 || docker network create course-java >/dev/null
docker volume inspect course-pgdata >/dev/null 2>&1 || docker volume create course-pgdata >/dev/null
if ! docker container inspect course-postgres >/dev/null 2>&1; then
 docker run -d --name course-postgres --network course-java -v course-pgdata:/var/lib/postgresql/data -e POSTGRES_DB=deploymentdb -e POSTGRES_USER=course -e POSTGRES_PASSWORD="$DB_PASSWORD" postgres:17 >/dev/null
else
 docker start course-postgres >/dev/null
fi
for attempt in {1..60}; do
 if docker exec course-postgres pg_isready -U course -d deploymentdb >/dev/null; then echo 'PostgreSQL fixture ready';exit 0;fi
 sleep 1
done
echo 'Database did not become ready' >&2;exit 1

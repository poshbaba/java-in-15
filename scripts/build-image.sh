#!/usr/bin/env bash
set -euo pipefail
root=$(cd "$(dirname "$0")/.." && pwd)
: "${IMAGE_TAG:=build-with-posh/deployment-manager:lesson}"
mvn -B -f "$root/projects/deployment-manager-api/pom.xml" clean verify
mkdir -p "$root/projects/deployment-manager-api/probe"
javac --release 21 -d "$root/projects/deployment-manager-api/probe" "$root/labs/HealthProbe.java"
docker build --platform linux/amd64 -t "$IMAGE_TAG" "$root/projects/deployment-manager-api"

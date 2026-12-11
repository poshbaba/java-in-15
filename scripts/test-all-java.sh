#!/usr/bin/env bash
set -euo pipefail
root=$(cd "$(dirname "$0")/.." && pwd)
while IFS= read -r pom;do
 echo "Testing ${pom#"$root/"}"
 mvn -B -f "$pom" clean verify
done < <(find "$root/episodes" -path '*/target' -prune -o -name pom.xml -print | sort)

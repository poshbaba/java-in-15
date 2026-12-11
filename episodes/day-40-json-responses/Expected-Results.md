# Expected results

GET /application -> 200 JSON; solution contains id, name, environment, totalReplicas, healthyReplicas.

## Challenge acceptance

- Response is valid JSON with all five summary fields.
- Replica values are numeric.
- Health endpoint continues to work.

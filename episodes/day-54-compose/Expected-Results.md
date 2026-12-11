# Expected results

# Expected result

Both services become healthy. GET /health returns UP. Registration followed by `docker compose ... down` (without -v) and `up -d --wait` retains data. `down -v` intentionally destroys the lab volume and is not part of the persistence test.


## Challenge acceptance

- Both services become healthy.
- A saved record remains after down/up.
- The persistence test never uses down -v.

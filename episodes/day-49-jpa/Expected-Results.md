# Expected results

Registration -> 201; saved data remains after fresh application startup against the same PostgreSQL instance.

## Challenge acceptance

- Registered application remains after restart.
- Duplicate name returns 409.
- Health checks include a database query.

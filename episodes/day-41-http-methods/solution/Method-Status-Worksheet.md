# Worked method/status worksheet

| Scenario | Request | Supplied status | Body |
|---|---|---|---|
| Retrieve the prepared example | GET /examples/application | 200 | Retrieved example |
| Create the prepared example | POST /examples/application | 201 | Created example |
| Replace the prepared example | PUT /examples/application | 200 | Replaced example |
| Delete the prepared example | DELETE /examples/application | 204 | Empty |

These handlers demonstrate semantics using fixed responses. They do not create or delete database records. Use curl -i to inspect status and body separately.

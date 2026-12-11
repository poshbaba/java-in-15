# Expected results

Injected application service works; solution GET /deployment-status -> 200, body Simulation ready.

## Challenge acceptance

- Application routes still work.
- GET /deployment-status returns Simulation ready.
- The controller receives its service rather than constructing it.

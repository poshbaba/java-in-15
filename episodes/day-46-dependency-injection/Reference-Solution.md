# Day 46 reference solution

## Required result

Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor.

## Walkthrough

1. Locate Service on the application service and its controller constructor.
2. Trace how the controller obtains its required dependency.
3. Add the second service/controller pair and call /deployment-status.

## Acceptance checklist

- Application routes still work.
- GET /deployment-status returns Simulation ready.
- The controller receives its service rather than constructing it.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Placing the class outside component scanning or manually constructing a service that needs managed dependencies.

## Scope

Constructor injection only. Bean scopes, profiles and advanced container configuration are deferred.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

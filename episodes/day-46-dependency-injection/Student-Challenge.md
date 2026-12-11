# Day 46 student challenge

## Task

Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor.

## Start

Copy the complete `demo/` directory into your own working directory, or follow its lab setup for non-Java lessons. Preserve the original. Inspect [the lesson](README.md) and [expected results](Expected-Results.md) before editing.

## Acceptance criteria

- Application routes still work.
- GET /deployment-status returns Simulation ready.
- The controller receives its service rather than constructing it.

## Hints

1. Locate Service on the application service and its controller constructor.
2. Add the second service/controller pair and call /deployment-status.
3. Placing the class outside component scanning or manually constructing a service that needs managed dependencies.

## Check your work

Run the included tests where available. Compare the observable output or HTTP behavior, then inspect the relevant implementation. A passing status from an unrelated command does not satisfy these criteria.

[Reference solution](Reference-Solution.md). For AWS exercises, retain real execution evidence separately; none is fabricated in this package.

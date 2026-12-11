# Day 41 reference solution

## Required result

Create a request/status worksheet for retrieval, creation, replacement and deletion; verify it against the prepared handlers.

## Walkthrough

1. Send GET, POST, PUT and DELETE to /examples/application.
2. Record the observed statuses 200, 201, 200 and 204.
3. Explain why the DELETE response has no body.

## Acceptance checklist

- Each method has the correct supplied status.
- DELETE 204 is recorded as an empty body.
- The worksheet identifies that no resource persistence is implemented here.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Assuming a method name alone guarantees the server implements the corresponding stored behavior.

## Scope

No full CRUD implementation. Required capstone endpoints remain the five endpoints in the contract.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

## Worked exercise

[Method-Status-Worksheet.md](solution/Method-Status-Worksheet.md)

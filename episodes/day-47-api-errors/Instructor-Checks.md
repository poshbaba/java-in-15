# Day 47 instructor checks

- Understand and run the supplied demo before recording.
- Confirm the learner has completed Constructor Dependency Injection.
- Explain the minimum required annotations/types when they first appear.
- Show the difference between the expected result and this common mistake: Catching every Exception and returning 200, which hides failure from the client.
- Invite the learner to pause; do not fill the challenge period with silence.
- Verify each acceptance criterion: Missing resource is 404 with NOT_FOUND.; Malformed/invalid input is 400 with INVALID_REQUEST.; Duplicate is 409 with CONFLICT.
- Preserve the boundary: Expected API failures only. Do not expose stack traces or database internals in response messages.
- Consult the root verification report for executed versus pending checks.

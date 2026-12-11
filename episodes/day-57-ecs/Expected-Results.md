# Expected results

# Expected result

The service uses the exact new task revision and reports HEALTHY. A stable-but-rolled-back service is a failure.


## Challenge acceptance

- Desired task count is one.
- The selected definition is the intended new revision.
- Container health is HEALTHY.
- The trusted workstation can verify the API.

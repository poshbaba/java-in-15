# Expected results

# Expected result

A passing test suite yields a successful build. An intentional assertion failure produces a nonzero Maven exit and prevents packaging success.


## Challenge acceptance

- The failure is caused by an intentional assertion, not missing setup.
- The repaired build passes.
- No AWS credentials are required for this CI job.

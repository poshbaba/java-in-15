# Expected results

# Expected result

Manual main-branch delivery assumes the lab role via OIDC, verifies tests before push, deploys a digest and verifies task revision and health. Live workflow execution is not claimed.


## Challenge acceptance

- OIDC trust is restricted to the intended repository and lab environment.
- Tests finish before publication.
- Running revision and digest match the intended release.
- Rollback evidence and cleanup status are recorded.

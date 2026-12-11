# Expected results

# Expected result

ECR reports a sha256 image digest for the new immutable tag. Account, region and digest vary.


## Challenge acceptance

- Each tag identifies an uploaded image.
- A sha256 digest is recorded.
- Reusing an immutable tag is treated as an error rather than overwritten.

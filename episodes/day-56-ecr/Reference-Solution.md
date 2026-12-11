# Day 56 reference solution

## Required result

Publish a second version with a new immutable tag and record both identifiers.

## Walkthrough

1. Read the repository URI from the lab stack outputs.
2. Set a new version tag and run the publication script.
3. Record the returned digest and compare a second distinct version.

## Acceptance checklist

- Each tag identifies an uploaded image.
- A sha256 digest is recorded.
- Reusing an immutable tag is treated as an error rather than overwritten.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Confusing the AWS account registry hostname with the repository URI including its path.

## Scope

Image publication only. No service update occurs in this lesson.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

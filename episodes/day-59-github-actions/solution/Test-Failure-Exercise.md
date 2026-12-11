# Intentional assertion failure and repair

In projects/deployment-manager-api/src/test/java/com/buildwithposh/ApiTest.java, temporarily change the /health status assertion from expected 200 to expected 418. The API still returns 200; this deliberately creates a failed test.

1. Run mvn clean verify from that project. Expected: nonzero exit and an assertion showing expected 418 versus actual 200.
2. On a disposable branch, push the intentional change and inspect the Java verification workflow. Expected: test step fails. No AWS job is involved.
3. Restore expected 200. Run the command again. Expected: passing suite and packaged JAR.
4. Push the correction and inspect the passing workflow. Retain those two workflow run URLs as live evidence.

The delivered source keeps the correct 200 assertion. No intentionally failing revision was committed to your repository by this task. The local project tests passed; GitHub workflow runs remain pending.

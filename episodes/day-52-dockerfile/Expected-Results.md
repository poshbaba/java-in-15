# Expected results

# Expected result

GET http://127.0.0.1:8080/health returns status 200 and body `UP` after startup. Logs vary by timestamp. The script removes only its own API container on exit; the PostgreSQL fixture and data volume remain.


## Challenge acceptance

- Tests succeed before docker build.
- The image contains the JAR and compiled probe.
- The non-root Java process starts and health returns UP.

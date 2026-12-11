# Expected result

GET http://127.0.0.1:8081/health returns status 200 and body `UP` after startup. Logs vary by timestamp. The script removes only its own API container on exit; the PostgreSQL fixture and data volume remain.

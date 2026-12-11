# Intentional failure

The app listens on container port 8080, but this demo publishes container port 8081. Host health requests fail and the script exits 1 after bounded retries. Inspect logs, then use solution/run.sh.

# Expected results

# Intentional failure

The app listens on container port 8080, but this demo publishes container port 8081. Host health requests fail and the script exits 1 after bounded retries. Inspect logs, then use solution/run.sh.


## Challenge acceptance

- The broken example terminates with a nonzero exit.
- The solution returns UP on host 8081.
- No database volume is deleted.

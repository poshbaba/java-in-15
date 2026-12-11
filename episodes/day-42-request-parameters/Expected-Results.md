# Expected results

GET /applications/1 -> 200; /999 -> 404; solution QA filter selects booking-api; STG -> [].

## Challenge acceptance

- QA returns booking-api only.
- STG returns [].
- An unknown id remains 404.

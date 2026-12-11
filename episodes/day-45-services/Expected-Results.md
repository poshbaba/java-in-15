# Expected results

Solution: first registration -> 201; canonical duplicate -> 409; missing id -> 404; unmatched collection -> [].

## Challenge acceptance

- First registration returns 201.
- Canonical duplicate returns 409.
- Listing and id lookup retain the original record.

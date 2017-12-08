# Time-Based Key-Value Store in Java

TimeMap keeps a separate history for each string key. Call set with strictly increasing timestamps for that key. Writes for different keys can be interleaved. An equal or earlier timestamp for the same key throws IllegalArgumentException.

A get returns the value at the latest stored timestamp less than or equal to the query. It returns the empty string if the key is missing or the query precedes its first write. With draft stored at time 2 and ready at time 5, a query at time 4 returns draft. Queries at time 5 or later return ready until another write occurs.

## How lookup works

Each history is an append-only array list. Binary search finds the first entry whose timestamp exceeds the query. Its predecessor is the answer, including when the query matches a timestamp exactly. If the search stops at index zero, no predecessor exists.

## Big O complexity

| Operation | Time |
| --- | --- |
| set | O(1) expected amortized |
| get | O(log(m + 2)) expected for m versions of the queried key |

These bounds assume constant-cost key hashing and equality. A read uses O(1) auxiliary space. For N writes, the store uses O(N) entries and references, in addition to the contents of the retained strings.

## Run

```sh
javac TimeMap.java
java TimeMap
```

Expected output

```text
draft
ready
```

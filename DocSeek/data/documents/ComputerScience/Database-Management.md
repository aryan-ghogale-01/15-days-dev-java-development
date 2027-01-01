Database Management | Notes on database indexing

A library database stores a checkout history in date order. Searching by membership number can require examining every checkout even when only two records match.

The first distinction is between rows inspected during a lookup and rows returned to the reader. They answer different questions. A database index connects a key to matching records. Maintaining it costs storage and extra writes each time a book changes hands.

Consider a borrowed book that was returned twice in error. How would that affect rows inspected during a lookup? State the assumption that makes the original comparison meaningful, and describe what happens if that assumption no longer holds.

Compare two runs that differ only in the number of records per member. Give each run a label and note the assumptions beside it. If the results look identical, check whether the measurement hides a difference between individual cases. Report the smallest example that would convince another reader that a difference exists.

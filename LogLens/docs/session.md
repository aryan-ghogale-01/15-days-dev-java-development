# LogLens terminal replay

Use a fresh project copy with the supplied data and an empty output folder. Run Main and enter the following lines. Blank lines mean press Enter. The first entry tests recovery from invalid menu input.

```text
z
2
1

2
3
ERROR
worker
2026-12-29 10:13:00
2026-12-29 10:13:50
4
5
6
7
```

## Captured output

Standard input was redirected, so prompts may share a line. The project root is shown as a dot where applicable. Durations, timestamps and worker order can vary.

```text
LogLens | Inspect service health and error bursts

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: Enter an integer from 1 to 7.
Choice: Action declined: Load a file first.

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: Log path (Enter for data/mixed-errors.log): Rows 480 | Valid 476 | Invalid 4 | 47 ms
INFO        264   55.46%
DEBUG        86   18.07%
WARN         87   18.28%
ERROR        39    8.19%
Top error: Worker exception: "retry", queue full=29
Incidents: 2

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: Rows 480 | Valid 476 | Invalid 4 | 47 ms
INFO        264   55.46%
DEBUG        86   18.07%
WARN         87   18.28%
ERROR        39    8.19%
Top error: Worker exception: "retry", queue full=29
Incidents: 2

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: Leave any filter blank. Dates: YYYY-MM-DD HH:mm:ss
Level: Keyword: Start: End: Matches: 3
2026-12-29 10:13:30 ERROR  Worker exception: "retry", queue full
2026-12-29 10:13:40 ERROR  Worker exception: "retry", queue full
2026-12-29 10:13:50 ERROR  Worker exception: "retry", queue full

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice:     29  Worker exception: "retry", queue full
    10  Request timeout

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: 2026-12-29T10:13:20 to 2026-12-29T10:16:20 | 19 errors | Worker exception: "retry", queue full
2026-12-29T10:54 to 2026-12-29T10:57 | 14 errors | Worker exception: "retry", queue full

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: Saved output/report.csv

-- LogLens --
1. Load Log File
2. View Analysis Summary
3. Filter Log Entries
4. View Frequent Errors
5. Detect Incidents
6. Export CSV Report
7. Exit
Choice: Goodbye.
```

# DocSeek terminal replay

Use a fresh project copy with the supplied data and an empty output folder. Run Main and enter the following lines. Blank lines mean press Enter. The first entry tests recovery from invalid menu input.

```text
z
1
absent-directory
1

2
3
Java queue
4
1
5
6
7
```

## Captured output

Standard input was redirected, so prompts may share a line. The project root is shown as a dot where applicable. Durations, timestamps and worker order can vary.

```text
DocSeek | Search your local notes by word frequency

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Enter an integer from 1 to 7.
Choice: Directory (Enter for sample): Action declined: Choose a readable directory.

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Directory (Enter for sample): Candidates: 25. Build with option 2.

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Saved documents: 25

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Search words:   1  Java-Programming.md | terms 1 | score 4
ComputerScience/Java-Programming.md
Java Programming | Notes on Java collections A Java application reads a
  2  Data-Structures.txt | terms 1 | score 3
ComputerScience/Data-Structures.txt
Data Structures | Notes on queue design A print room handles jobs from several classes. A first-in 
  3  Cloud-Computing.txt | terms 1 | score 1
Engineering/Cloud-Computing.txt
ed pool of workers. A burst in one queue can consume the capacity needed by another service. The first dist

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Result: Java Programming | Notes on Java collections

A Java application reads attendance events and prints a roster of distinct students. A list preserves duplicate arrivals while a set removes repeated identifiers.

The first distinction is between the number of distinct student keys and the number of check-in events. They answer different questions. A Java hash map can link every student to an event count. Iteration order depends on the chosen collection, so a sorted report needs an explicit rule.

Consider a student who checks in twice. How would that affect the number of distinct student keys? St

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Root ./data/documents
Documents 25 | Words 2913 | Unique 871 | Skipped 0 | 52 ms
assumption           50
different            43
what                 40
between              39
first                38
comparison           37
describe             36
notes                34
would                32
if                   31

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Loaded documents: 25

-- DocSeek --
1. Scan Document Directory
2. Build Search Index
3. Search Documents
4. Preview Document
5. View Index Statistics
6. Load Saved Index
7. Exit
Choice: Goodbye.
```

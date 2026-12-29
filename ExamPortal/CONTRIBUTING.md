# Contributing to ExamPortal

Welcome to ExamPortal. Register for a ten-question computer science practice paper. Multiple contributions, issues and pull requests across projects are welcome. Original ideas beyond this catalogue are encouraged. **Your pull request is your submission.**

## Start a development branch

Fork [the Java repository](https://github.com/jitacm/15-days-dev-java-development) on GitHub. Install a JDK 17 distribution and Git. Replace YOUR-LOGIN below with your GitHub login.

```
git clone https://github.com/YOUR-LOGIN/15-days-dev-java-development.git
cd 15-days-dev-java-development
git switch -c feature/examportal-exam-timer
cd ExamPortal
java -version
javac -version
javac --release 17 -Xlint:all -d out -sourcepath src src/Main.java
java -cp out Main
```

Use a descriptive lowercase branch such as `feature/examportal-exam-timer`. Prefix fixes with `fix/` and documentation changes with `docs/`.

## Read the code

Trace a menu choice from [Main](src/Main.java) through [ExamService](src/service/ExamService.java). Inspect [Exam](src/model/Exam.java) for the record or workflow being changed and [InputHelper](src/util/InputHelper.java) for shared parsing. Check the [walkthrough](README.md#how-to-use) against the terminal before editing.

**Design constraint** — Keep paper order, answer keys and recorded marks consistent. Test with two student IDs.

## Engineering guidelines

- Use Java 17, four spaces, UpperCamelCase classes, lowerCamelCase methods and fields, and UPPER_SNAKE_CASE constants. Keep Main in the default package. Place domain objects in model, workflows in service and reusable parsing in util.
- Keep fields private. Give each state change an explicit meaning. Prefer composition over an inheritance hierarchy for shared display code.
- Use typed collections. Document key uniqueness, expected iteration order and whether callers receive a copy. Avoid exposing mutable internal lists.
- Read complete lines. Validate before changing state. Catch specific conversion or I/O errors, identify the field or file and show a recovery step. Let the menu handle end of input.
- For new file operations use project-relative paths, UTF-8, try-with-resources and fictional fixtures. Check missing files and malformed records. Preserve existing data when a write fails.
- Explain public contracts with JavaDoc, especially units, allowed states, return values and exceptions. Keep the README, diagrams, examples and tests in sync. Separate proposed changes from available commands.

## Contribution catalogue

The following 33 proposals describe possible additions. Difficulty indicates estimated effort. Adapt the approach to the code and document the behavior you implement.

## Beginner ideas

### Random question selection

**Beginner** · Java Collections

Draw a varied ten-question paper.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — Every paper contains ten distinct bank IDs. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Bank contains exactly ten.

### Subject-wise examinations

**Beginner** · Java Collections

Practice a selected subject.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — All presented prompts belong to the requested subject. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Fewer than ten available.

### Difficulty-based questions

**Beginner** · Input validation

Label questions by difficulty.

- **Approach and Java concepts** — Validate the whole line before assigning fields. Give a format hint and retry the affected prompt.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — A requested level excludes all other levels. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Unrecognized labels.

### Previous question navigation

**Beginner** · Core functionality

Revisit an earlier prompt.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Going back displays the previously selected answer. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — First question.

### Answer modification

**Beginner** · Core functionality

Replace an answer before submission.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Only the final selection affects the score. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Edit after submission.

### Question editing

**Beginner** · Core functionality

Edit a prompt with its answer key.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — After correction the updated choice earns credit. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Invalid option label.

### Question deletion

**Beginner** · Core functionality

Retire an obsolete question.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Removing a spare question leaves a playable paper. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Only ten remain.

### Student ranking

**Beginner** · Java Collections

Rank completed scores consistently.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — Higher marks precede lower ones with a documented tie rule. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Equal scores.

### Configurable passing criteria

**Beginner** · Input validation

Define an inclusive pass threshold.

- **Approach and Java concepts** — Validate the whole line before assigning fields. Give a format hint and retry the affected prompt.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — A score of 60 passes at a threshold of 60. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Outside 0 to 100.

### Documentation improvements

**Beginner** · Documentation

Explain the question file contract.

- **Approach and Java concepts** — Replay a fresh terminal session and record the prompts, expected output and recovery steps in Markdown.
- **Suggested files** — `README.md`, `tests/TEST_CASES.md`.
- **Acceptance** — A contributor can append a valid eight-field row. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Embedded comma.

### Bank diagnostics

**Beginner** · Exception handling

Give a precise column and row for a malformed record.

- **Approach and Java concepts** — Catch the narrow exception at the parsing boundary and retain a valid session. Give the user a corrective prompt.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — An invalid answer key reports its line without exposing the key. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Empty last field.

### Prompt wrapping

**Beginner** · User experience

Keep long question text readable on narrow terminals.

- **Approach and Java concepts** — Use a dedicated display method with printf widths and an explicit fallback for long content.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — A long stem wraps without splitting its option labels. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Single long word.

## Intermediate ideas

### Random answer option ordering

**Intermediate** · Object-oriented programming

Rearrange answer choices without changing correctness.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — The same answer text still earns one mark at a new position. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Duplicate choice labels.

### Examination timer

**Intermediate** · Date and time

Show a time budget at each prompt.

- **Approach and Java concepts** — Use java.time values and a reproducible reference date or Clock. Define how equality is handled.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Remaining time never increases during an attempt. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Clock crosses midnight.

### Automatic submission

**Intermediate** · Date and time

Finalize expired attempts when control returns to the program.

- **Approach and Java concepts** — Use java.time values and a reproducible reference date or Clock. Define how equality is handled.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Late answers add no marks and only one result is saved. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Expiry at last answer.

### Skip question functionality

**Intermediate** · Object-oriented programming

Allow a question to remain unanswered.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Skipping produces no credit and preserves numbering. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Every question skipped.

### Mark for review

**Intermediate** · Java Collections

Flag prompts that need review.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Marking twice does not duplicate a question in the review list. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — No flags.

### Negative marking

**Intermediate** · Calculation rules

Penalize incorrect responses at a stated rate.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Four correct and two wrong at 0.25 penalty yield 3.50. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — All wrong.

### Configurable marking schemes

**Intermediate** · Calculation rules

Allow custom credit per answer.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Two marks per correct answer give a maximum of 20. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Zero maximum.

### Multiple examination attempts

**Intermediate** · Object-oriented programming

Let a learner repeat a paper.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — The second result does not erase the first. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Different learner ID.

### Student result history

**Intermediate** · Java Collections

Browse a learner's prior scores.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Two completed papers appear in attempt order. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — No completed papers.

### Permanent result storage

**Intermediate** · File handling

Restore results across launches.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — Saved scores reopen under the original student ID. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Unknown student.

### Question addition

**Intermediate** · File handling

Add a validated question to the bank.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — One new unique entry raises the loaded count to 31. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Duplicate question ID.

### Additional question banks

**Intermediate** · File handling

Load named practice files independently.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — Selecting a new bank changes the question IDs shown. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Missing alternate bank.

### Answer explanations

**Intermediate** · Object-oriented programming

Offer explanations after submission.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — A learner can read why a selected answer was wrong. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Missing explanation.

### Detailed examination review

**Intermediate** · Java Collections

Compare selected and correct answers after completion.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Review contains exactly ten rows in paper order. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Repeated viewing.

### Subject-wise performance analysis

**Intermediate** · Java Collections

Summarize marks per topic.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — The five topic subtotals sum to the paper score. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Unrepresented topic.

### Performance improvement statistics

**Intermediate** · Java Collections

Show progress between attempts.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Moving from 60 to 80 gives a 20 percentage point gain. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — No previous score.

### Result report generation

**Intermediate** · File handling

Produce a readable individual report.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — Student ID and marks match the terminal result. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Existing report.

### CSV result export

**Intermediate** · File handling

Export a summary row per result.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — Every exported score is associated with the correct learner. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Comma in department.

### Automated testing

**Intermediate** · Testing

Exercise grading and malformed input.

- **Approach and Java concepts** — Drive the service with a Scanner over fixed text or test the model directly. Use a plain Java test class that reports failures.
- **Suggested files** — `tests/ExamServiceTest.java` (new), `tests/TEST_CASES.md`, `src/service/ExamService.java`.
- **Acceptance** — The reference key scores ten and an invalid letter earns no automatic credit. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Blank entry.

### Protect choices

**Intermediate** · Code quality

Prevent external mutation of answer arrays.

- **Approach and Java concepts** — Extract a named method or class with a small public interface. Compare behavior against existing terminal cases.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`, `src/model/Exam.java`.
- **Acceptance** — Editing a returned array cannot rewrite an option. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Repeated reads.

## Advanced ideas

### Question search

**Advanced** · Performance optimization

Index questions for repeated subject lookups.

- **Approach and Java concepts** — Compare an indexed lookup with a linear reference on a large fictional fixture. Check index consistency after writes.
- **Suggested files** — `src/service/ExamService.java`, `src/Main.java`.
- **Acceptance** — All six original Java prompts are reachable without duplicates. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Subject casing.

## Verification and commits

Repeat the strict build above and resolve warnings. Run the [manual checks](tests/TEST_CASES.md), add cases for new behavior and record what was actually run. Include an invalid input and a boundary case. Keep compiled output, IDE settings and personal information out of commits.

From this project directory review `git status` and `git diff`, then stage the relevant paths with `git add`. Example commit messages for proposed changes follow.

```text
feat(ExamPortal): random question selection
test(ExamPortal): cover bank diagnostics
```

Push with `git push -u origin HEAD`. Open **Compare & pull request** on GitHub, target the upstream repository's default branch, check the changed files and include the following details.

### Pull request template

```text
Project and motivation
Related issues, if applicable
Behavior before and after
How to reproduce with fictional input
JDK and OS used
Checks run, actual results and checks outstanding
Compatibility or data format changes
```

### Review checklist

- [ ] Strict compilation succeeds and the documented launch command works.
- [ ] Keep paper order, answer keys and recorded marks consistent. Test with two student IDs.
- [ ] Invalid input and cancellation preserve the prior state.
- [ ] Examples, diagrams and test status match the changes.
- [ ] No binaries, real identities or unrelated edits are included.

## Issues and community

Search existing reports for related observations. Use a descriptive project-prefixed title, reproduce on a fresh session and include the relevant details below. Use fictional records and remove personal paths.

### Bug report template

```text
Project, OS and JDK
Starting data and menu sequence
Expected behavior
Observed behavior and relevant output
Frequency and impact
```

### Feature request template

```text
User need and example workflow
Proposed behavior and affected classes
Edge cases and compatibility
How reviewers can verify success
```

Be respectful in reviews. Explain trade-offs with examples, credit contributors, welcome beginner questions and discuss behavior without personal criticism.

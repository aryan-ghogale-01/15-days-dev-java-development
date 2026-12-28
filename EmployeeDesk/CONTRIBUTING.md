# Contributing to EmployeeDesk

Welcome to EmployeeDesk. Register staff and look up job titles or monthly pay. Multiple contributions, issues and pull requests across projects are welcome. Original ideas beyond this catalogue are encouraged. **Your pull request is your submission.**

## Start a development branch

Fork [the Java repository](https://github.com/jitacm/15-days-dev-java-development) on GitHub. Install a JDK 17 distribution and Git. Replace YOUR-LOGIN below with your GitHub login.

```
git clone https://github.com/YOUR-LOGIN/15-days-dev-java-development.git
cd 15-days-dev-java-development
git switch -c feature/employeedesk-attendance
cd EmployeeDesk
java -version
javac -version
javac --release 17 -Xlint:all -d out -sourcepath src src/Main.java
java -cp out Main
```

Use a descriptive lowercase branch such as `feature/employeedesk-attendance`. Prefix fixes with `fix/` and documentation changes with `docs/`.

## Read the code

Trace a menu choice from [Main](src/Main.java) through [EmployeeService](src/service/EmployeeService.java). Inspect [Employee](src/model/Employee.java) for the record or workflow being changed and [InputHelper](src/util/InputHelper.java) for shared parsing. Check the [walkthrough](README.md#how-to-use) against the terminal before editing.

**Design constraint** — Keep staff IDs stable. Never use a row position as a personnel number.

## Engineering guidelines

- Use Java 17, four spaces, UpperCamelCase classes, lowerCamelCase methods and fields, and UPPER_SNAKE_CASE constants. Keep Main in the default package. Place domain objects in model, workflows in service and reusable parsing in util.
- Keep fields private. Give each state change an explicit meaning. Prefer composition over an inheritance hierarchy for shared display code.
- Use typed collections. Document key uniqueness, expected iteration order and whether callers receive a copy. Avoid exposing mutable internal lists.
- Read complete lines. Validate before changing state. Catch specific conversion or I/O errors, identify the field or file and show a recovery step. Let the menu handle end of input.
- For new file operations use project-relative paths, UTF-8, try-with-resources and fictional fixtures. Check missing files and malformed records. Preserve existing data when a write fails.
- Explain public contracts with JavaDoc, especially units, allowed states, return values and exceptions. Keep the README, diagrams, examples and tests in sync. Separate proposed changes from available commands.

## Contribution catalogue

The following 29 proposals describe possible additions. Difficulty indicates estimated effort. Adapt the approach to the code and document the behavior you implement.

## Beginner ideas

### Employee deletion

**Beginner** · Core functionality

Retire a departed employee after confirmation.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Removing 1001 leaves nine staff and search fails for 1001. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Cancelled deletion.

### Employee department transfer

**Beginner** · Core functionality

Move staff between teams without losing pay details.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Transfer Mira to IT and preserve her ID and salary. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Same department.

### Employee contact editing

**Beginner** · Input validation

Correct a phone number after previewing the change.

- **Approach and Java concepts** — Validate the whole line before assigning fields. Give a format hint and retry the affected prompt.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — A valid ten-digit replacement retains its leading zero. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Nine digits.

### Name-based searching

**Beginner** · Java Collections

Locate staff using part of a name.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Searching mira returns Mira Sen regardless of case. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Names shared by coworkers.

### Department-based filtering

**Beginner** · Java Collections

Limit the directory to a named team.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Design shows two seeded employees. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — No matches.

### Salary-based filtering

**Beginner** · Java Collections

List pay within an inclusive monthly range.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Both endpoints appear for 42000 to 43500. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Reversed limits.

### Employee sorting by name

**Beginner** · Java Collections

Give reception an alphabetical directory.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Ali as a first name sorts before Mira. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Different letter case.

### Employee sorting by salary

**Beginner** · Java Collections

Rank staff by monthly pay.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Descending order puts Ria Ali first. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Salary ties.

### Employee sorting by joining date

**Beginner** · Java Collections

Show the longest-serving staff at the top.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — January 2023 precedes October 2023. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Same joining date.

### Improved contact validation

**Beginner** · Input validation

Accept documented phone formats consistently.

- **Approach and Java concepts** — Validate the whole line before assigning fields. Give a format hint and retry the affected prompt.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — Spacing normalizes to the same ten digits. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Letters mixed with digits.

### Documentation improvements

**Beginner** · Documentation

Teach the difference between search and salary lookup.

- **Approach and Java concepts** — Replay a fresh terminal session and record the prompts, expected output and recovery steps in Markdown.
- **Suggested files** — `README.md`, `tests/TEST_CASES.md`.
- **Acceptance** — A reader finds Mira and verifies pay using the documented prompts. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — ID entered as text.

### Date recovery

**Beginner** · Exception handling

Explain a malformed joining date separately from a future date.

- **Approach and Java concepts** — Catch the narrow exception at the parsing boundary and retain a valid session. Give the user a corrective prompt.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — A bad month and a future year give different hints. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Leap day.

### Directory widths

**Beginner** · User experience

Make clipped job titles obvious.

- **Approach and Java concepts** — Use a dedicated display method with printf widths and an explicit fallback for long content.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Long titles end with an ellipsis and search shows full text. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Exactly 25 characters.

## Intermediate ideas

### Permanent employee record storage

**Intermediate** · File handling

Keep personnel changes across launches.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — A new title survives restart and the next ID stays unique. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Truncated save.

### Loading records from CSV files

**Intermediate** · File handling

Populate the staff directory from a supplied sheet.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Import ten rows and report the line of a bad date. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Repeated staff ID.

### Attendance management

**Intermediate** · Object-oriented programming

Record presence per person and calendar date.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Two checks on the same date never double count. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Date before joining.

### Leave management

**Intermediate** · Object-oriented programming

Track periods of approved absence.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — A conflicting request leaves the earlier approval intact. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Adjacent intervals.

### Salary increment calculation

**Intermediate** · Calculation rules

Preview a raise without changing stored pay.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Ten percent on 42000 yields 46200.00. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Negative percentage.

### Bonus calculation

**Intermediate** · Calculation rules

Add a one-time award to the monthly preview.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — A 500 award gives Mira 42500 without changing base pay. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Zero bonus.

### Configurable salary deductions

**Intermediate** · Calculation rules

Itemize deductions and net salary.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Two deductions of 100 reduce 42000 to 41800. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Deductions exceed gross.

### Payslip generation

**Intermediate** · File handling

Deliver a readable monthly statement.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — A saved slip names the period and reconciles gross and net. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Existing filename.

### Department-wise employee count

**Intermediate** · Java Collections

Compare headcounts across teams.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Grouped totals sum to ten on fresh data. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Inconsistent case.

### Department-wise average salary

**Intermediate** · Java Collections

Compare pay by team.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Design average equals 48000.00 on fresh data. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Team has no members.

### Employee experience calculation

**Intermediate** · Date and time

Show completed years of service.

- **Approach and Java concepts** — Use java.time values and a reproducible reference date or Clock. Define how equality is handled.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — A join on 2023-01-10 reaches one year on 2024-01-10. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Leap-day hire.

### Employee promotion history

**Intermediate** · Object-oriented programming

Retain successive role changes.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Two promotions retain both earlier titles in order. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Title unchanged.

### CSV report export

**Intermediate** · File handling

Share a directory without disclosing pay or contacts.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — Header and ten rows open as separate columns. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Comma in name.

### Automated testing

**Intermediate** · Testing

Check record isolation on edits.

- **Approach and Java concepts** — Drive the service with a Scanner over fixed text or test the model directly. Use a plain Java test class that reports failures.
- **Suggested files** — `tests/EmployeeServiceTest.java` (new), `tests/TEST_CASES.md`, `src/service/EmployeeService.java`.
- **Acceptance** — Changing 1001 leaves 1002 unchanged and size stays ten. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Missing ID.

### Separate pay display

**Intermediate** · Code quality

Keep formatting separate from employee lookup.

- **Approach and Java concepts** — Extract a named method or class with a small public interface. Compare behavior against existing terminal cases.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`, `src/model/Employee.java`.
- **Acceptance** — Salary formatting has a direct regression check. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — One paisa.

## Advanced ideas

### Duplicate employee detection

**Advanced** · Performance optimization

Warn about reused contact numbers at entry.

- **Approach and Java concepts** — Compare an indexed lookup with a linear reference on a large fictional fixture. Check index consistency after writes.
- **Suggested files** — `src/service/EmployeeService.java`, `src/Main.java`.
- **Acceptance** — A repeated phone prompts review while an unrelated number does not. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Shared household contact.

## Verification and commits

Repeat the strict build above and resolve warnings. Run the [manual checks](tests/TEST_CASES.md), add cases for new behavior and record what was actually run. Include an invalid input and a boundary case. Keep compiled output, IDE settings and personal information out of commits.

From this project directory review `git status` and `git diff`, then stage the relevant paths with `git add`. Example commit messages for proposed changes follow.

```text
feat(EmployeeDesk): permanent employee record storage
test(EmployeeDesk): cover date recovery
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
- [ ] Keep staff IDs stable. Never use a row position as a personnel number.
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

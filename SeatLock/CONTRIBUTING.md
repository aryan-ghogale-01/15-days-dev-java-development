# Working on SeatLock

Welcome to the Java Development community. A booking clerk can inspect a coach, issue a PNR, review a queue and cancel a booking. A separate demonstration lets a class watch five simultaneous requests compete for a single seat.

## Prepare your workspace

Install Git and a full JDK 21. Check `java -version` and `javac -version` in a new terminal. Fork [the upstream repository](https://github.com/jitacm/15-days-dev-java-development) on GitHub and replace YOUR_USERNAME with your login.

```sh
git clone https://github.com/YOUR_USERNAME/15-days-dev-java-development.git
cd 15-days-dev-java-development
cd SeatLock
git checkout -b feature/descriptive-branch-name
```

Use this directory as the working directory for all Java commands. From here, the repository root is one level up.

## Read the code

Trace a menu action from [Main](src/Main.java) through [ConsoleUI](src/ui/ConsoleUI.java) into [Bookings](src/services/Bookings.java). The model package holds typed records and utilities handle input. Bookings owns a seat array and waiting queue for each train. Ticket.change replaces a reservation record. Race constructs a separate Bookings object without a file store. Try-with-resources closes the executor after the futures complete.

**Review context** — Use age 1 through 120, ten contact digits, a comma-free name and the exact YYYY-MM-DD date. Dates belong to the fictional schedule and are independent of today's date. After a live change output/requests.csv supersedes the sample. Startup replays bookings and cancellations in sequence to reconstruct seats and waiting order. Keep the timetable stable during replay. Atomic replacement and a session lock protect the journal. Race uses no file and its PNRs are local to that run.

## Code and documentation

- Follow Java 21 conventions. Use UpperCamelCase types, lowerCamelCase variables and methods, and UPPER_SNAKE_CASE constants. Use two spaces for indentation and keep imports explicit.
- Keep menu prompts separate from computation. Validate input before mutating shared state. Catch specific errors close to their source and preserve informative messages.
- Keep paths relative to this project. Use fictional examples. Keep generated output and local machine paths out of commits.
- Explain public contracts and non-obvious decisions in JavaDoc. Keep the menu instructions, file formats and diagrams accurate. Add source paths to `sources.txt` whenever the compilation unit list changes.

## Build and check

```sh
javac -encoding UTF-8 -d out "@sources.txt"
java -cp out Main
```

After leaving the menu, compile the standard-library checks against the application classes.

```sh
javac -encoding UTF-8 -cp out -d out tests/Checks.java
java -cp out Checks
```

Run the [manual cases](README.md#testing-instructions) in a disposable copy. Compare the affected behavior with the baseline. Record the commands, operating system, Java version, observed results and any checks you could not run.

## Commit and submit

Review the diff before staging. Use a descriptive imperative subject, explain the reason in the body when useful, and replace the example text with an accurate description. Stage new files by their relative paths.

```sh
git status
git diff
git add -p .
git diff --cached
git commit -m "Describe the change and its purpose"
git push -u origin HEAD
```

Open a pull request from your branch to the upstream default branch. The pull request is your submission.

### Pull request description

- **Purpose** — What prompted the change and who benefits?
- **Implementation** — What changed, and which behavior is preserved?
- **Verification** — Which commands and sample inputs demonstrate the result?
- **Compatibility** — Are stored data or existing commands affected?

### Review checklist

- [ ] The documented build runs with the Java standard library.
- [ ] Tests cover the behavior described in the pull request.
- [ ] Relevant examples and file paths match the implementation.
- [ ] The diff contains no build output, personal data or unrelated edits.

Discuss the behavior respectfully, acknowledge prior work and support review comments with reproducible examples. Explain decisions and summarize follow-up changes for reviewers.

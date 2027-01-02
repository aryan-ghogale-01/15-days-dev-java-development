# Working on LogLens

Welcome to the Java Development community. A developer can investigate local application logs, compare severity distributions and identify short periods of repeated failures. The report keeps counts and time spans together for review.

## Prepare your workspace

Install Git and a full JDK 21. Check `java -version` and `javac -version` in a new terminal. Fork [the upstream repository](https://github.com/jitacm/15-days-dev-java-development) on GitHub and replace YOUR_USERNAME with your login.

```sh
git clone https://github.com/YOUR_USERNAME/15-days-dev-java-development.git
cd 15-days-dev-java-development
cd LogLens
git checkout -b feature/descriptive-branch-name
```

Use this directory as the working directory for all Java commands. From here, the repository root is one level up.

## Read the code

Trace a menu action from [Main](src/Main.java) through [ConsoleUI](src/ui/ConsoleUI.java) into [Analysis](src/services/Analysis.java). The model package holds typed records and utilities handle input. Analysis reads and sorts valid Entry records and stores severity counts. Times rejects impossible dates. Incident summarizes a merged span. The same analysis supplies the console and CSV so both use identical counts.

**Review context** — Use a positive integer threshold and 1 to 1440 minutes. Severity is normalized to uppercase and keyword matching ignores case. Start must not follow end. A blank message is malformed. Import does not edit the log. The active analysis lives in memory. output/report.csv stores metric, count, percent, start, end and message. Empty columns are inapplicable. Message fields are double-quoted and embedded quotes doubled. Read external messages as plain text when opening CSV files.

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

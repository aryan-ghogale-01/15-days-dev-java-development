# Working on DocSeek

Welcome to the Java Development community. A reader who remembers the contents of a note can retrieve it even after forgetting the filename. DocSeek searches local text and Markdown files and displays the first matching passage.

## Prepare your workspace

Install Git and a full JDK 21. Check `java -version` and `javac -version` in a new terminal. Fork [the upstream repository](https://github.com/jitacm/15-days-dev-java-development) on GitHub and replace YOUR_USERNAME with your login.

```sh
git clone https://github.com/YOUR_USERNAME/15-days-dev-java-development.git
cd 15-days-dev-java-development
cd DocSeek
git checkout -b feature/descriptive-branch-name
```

Use this directory as the working directory for all Java commands. From here, the repository root is one level up.

## Read the code

Trace a menu action from [Main](src/Main.java) through [ConsoleUI](src/ui/ConsoleUI.java) into [Index](src/services/Index.java). The model package holds typed records and utilities handle input. Index stores the root and a relative path per document. Text supplies the same normalization for documents and queries. Hit carries the path, number of matched distinct terms and relevance score. Original files are read again for display.

**Review context** — Choose a readable directory without symbolic links. Only regular .txt and .md files qualify, ignoring extension case. Empty queries are rejected and stop-word-only searches produce no hits. output/index.tsv begins with the absolute root and a second line of skipped count and build milliseconds separated by a tab. D rows contain relative paths. W rows contain token, relative path and frequency. Only the index is saved. Snippets and previews read the current file. Keep the snapshot private because it contains paths and words. Rebuild after moving the folder.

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

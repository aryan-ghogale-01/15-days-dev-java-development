# Contributing to CafeDesk

Welcome to CafeDesk. Build an order, check line totals and print a receipt. Multiple contributions, issues and pull requests across projects are welcome. Original ideas beyond this catalogue are encouraged. **Your pull request is your submission.**

## Start a development branch

Fork [the Java repository](https://github.com/jitacm/15-days-dev-java-development) on GitHub. Install a JDK 17 distribution and Git. Replace YOUR-LOGIN below with your GitHub login.

```
git clone https://github.com/YOUR-LOGIN/15-days-dev-java-development.git
cd 15-days-dev-java-development
git switch -c feature/cafedesk-discount-system
cd CafeDesk
java -version
javac -version
javac --release 17 -Xlint:all -d out -sourcepath src src/Main.java
java -cp out Main
```

Use a descriptive lowercase branch such as `feature/cafedesk-discount-system`. Prefix fixes with `fix/` and documentation changes with `docs/`.

## Read the code

Trace a menu choice from [Main](src/Main.java) through [CafeService](src/service/CafeService.java). Inspect [Order](src/model/Order.java) for the record or workflow being changed and [InputHelper](src/util/InputHelper.java) for shared parsing. Check the [walkthrough](README.md#how-to-use) against the terminal before editing.

**Design constraint** — Keep each line tied to the price used at purchase. Reprinting a receipt must not add a second sale.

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

### Add new menu items

**Beginner** · Core functionality

Expand the menu during service.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — The next item receives an unused ID and can be ordered. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Repeated name.

### Remove menu items

**Beginner** · Core functionality

Retire an item without breaking pending bills.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Removed items disappear from the menu but earlier totals remain valid. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Invalid ID.

### Item availability management

**Beginner** · Core functionality

Switch sold-out items back into stock.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Mango Tart becomes orderable when enabled. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Disable an item already ordered.

### Category-based filtering

**Beginner** · Java Collections

Make menu browsing easier by section.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`.
- **Acceptance** — Desserts shows five sample entries. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Unknown category.

### Menu search

**Beginner** · Java Collections

Find items by partial name.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`.
- **Acceptance** — Coffee finds Filter Coffee. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Mixed case.

### Price-based sorting

**Beginner** · Java Collections

Compare products by unit cost.

- **Approach and Java concepts** — Build a separate ArrayList view with a predicate or Comparator. Keep the source order intact.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`.
- **Acceptance** — Samosa precedes Filter Coffee in ascending order. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Equal prices.

### Update ordered quantities

**Beginner** · Core functionality

Adjust a line without removing and readding it.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Changing tea quantity to three yields 76.50. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Billed order.

### Table number management

**Beginner** · Input validation

Record the table for dine-in service.

- **Approach and Java concepts** — Validate the whole line before assigning fields. Give a format hint and retry the affected prompt.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — A valid table number appears on the current order. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Negative number.

### Order cancellation

**Beginner** · Core functionality

Cancel an open tab with confirmation.

- **Approach and Java concepts** — Look up the target first. Validate the change and ask before replacing existing state.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Declining cancellation retains every line. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Already billed.

### Payment method recording

**Beginner** · Input validation

Capture the chosen tender on the bill.

- **Approach and Java concepts** — Validate the whole line before assigning fields. Give a format hint and retry the affected prompt.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — A valid cash selection appears on reprint. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Unknown method.

### Documentation improvements

**Beginner** · Documentation

Explain the difference between line numbers and menu IDs.

- **Approach and Java concepts** — Replay a fresh terminal session and record the prompts, expected output and recovery steps in Markdown.
- **Suggested files** — `README.md`, `tests/TEST_CASES.md`.
- **Acceptance** — A reader removes a second line containing item 7. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Duplicate item lines.

### Quantity overflow

**Beginner** · Exception handling

Distinguish excessive digit counts from nonnumeric quantities.

- **Approach and Java concepts** — Catch the narrow exception at the parsing boundary and retain a valid session. Give the user a corrective prompt.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/util/InputHelper.java`.
- **Acceptance** — Overflow leaves the line list unchanged. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Huge integer.

### Receipt width

**Beginner** · User experience

Align totals for large lines.

- **Approach and Java concepts** — Use a dedicated display method with printf widths and an explicit fallback for long content.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`.
- **Acceptance** — The right column still fits 999 wraps. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Long item name.

## Intermediate ideas

### Update menu item prices

**Intermediate** · Calculation rules

Revise future prices without rewriting an existing order line.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — A tea added before a price rise retains 25.50. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Zero price.

### Customer information management

**Intermediate** · Object-oriented programming

Associate an optional customer with an order.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — A supplied name appears on the receipt. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Walk-in guest.

### Dine-in and takeaway orders

**Intermediate** · Object-oriented programming

Differentiate takeaway from dine-in.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Takeaway can proceed without a table. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Mode change after billing.

### Multiple active orders

**Intermediate** · Java Collections

Let staff switch between open tabs.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Adding tea on tab A leaves tab B unchanged. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Missing tab.

### Discount coupons

**Intermediate** · Calculation rules

Redeem a named discount once.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — A valid coupon reduces the total once even on reprint. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Expired code.

### Percentage-based discounts

**Intermediate** · Calculation rules

Apply a percentage reduction to the subtotal.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Ten percent off 51 yields 45.90. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Rate above 100.

### Configurable tax calculation

**Intermediate** · Calculation rules

Show configured tax separately.

- **Approach and Java concepts** — Separate the formula from input. Use BigDecimal and document the rounding point and accepted range.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Five percent on 100 adds 5.00. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Fractional paise.

### Loyalty reward points

**Intermediate** · Java Collections

Credit points to returning guests.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Reprinting a receipt leaves points unchanged. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Missing customer.

### Order history

**Intermediate** · Object-oriented programming

Retain past bills for inspection.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Starting a new tab leaves the old item quantities unchanged. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Empty tab.

### File-based receipt generation

**Intermediate** · File handling

Keep a text receipt for each finalized order.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`.
- **Acceptance** — Saved receipt matches terminal total and line count. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Unwritable folder.

### Permanent menu storage

**Intermediate** · File handling

Preserve menu edits between shifts.

- **Approach and Java concepts** — Use a relative Path and a buffered UTF-8 reader or writer. Define the format and handle IOException without losing live records.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`.
- **Acceptance** — Updated price and sold-out state survive restart. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Malformed decimal.

### Daily sales reports

**Intermediate** · Java Collections

Sum finalized receipts for a selected date.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Two billed orders sum exactly and reprints add nothing. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — No sales.

### Most ordered item statistics

**Intermediate** · Java Collections

Rank menu items by total units sold.

- **Approach and Java concepts** — Group by a stable key with a HashMap. Derive each summary or linked view from its own group.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Two orders of two teas outrank three coffees. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Tied counts.

### Order preparation status

**Intermediate** · Object-oriented programming

Show kitchen progress separately from payment.

- **Approach and Java concepts** — Encapsulate the state in a model and expose a named operation that protects the transition rules.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — A prepared order retains its original amount. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Repeated preparation.

### Automated testing

**Intermediate** · Testing

Exercise billing with paise and removals.

- **Approach and Java concepts** — Drive the service with a Scanner over fixed text or test the model directly. Use a plain Java test class that reports failures.
- **Suggested files** — `tests/CafeServiceTest.java` (new), `tests/TEST_CASES.md`, `src/service/CafeService.java`.
- **Acceptance** — Two teas plus one samosa total 71 and removing tea leaves 20. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Empty order.

### Hide order internals

**Intermediate** · Code quality

Prevent aliasing of the supplied line collection.

- **Approach and Java concepts** — Extract a named method or class with a small public interface. Compare behavior against existing terminal cases.
- **Suggested files** — `src/service/CafeService.java`, `src/Main.java`, `src/model/Order.java`.
- **Acceptance** — Changing a constructor argument cannot alter a live order. Include a reproducible check for the boundary below and verify unrelated records remain intact.
- **Edge case** — Empty collection.

## Advanced ideas

## Verification and commits

Repeat the strict build above and resolve warnings. Run the [manual checks](tests/TEST_CASES.md), add cases for new behavior and record what was actually run. Include an invalid input and a boundary case. Keep compiled output, IDE settings and personal information out of commits.

From this project directory review `git status` and `git diff`, then stage the relevant paths with `git add`. Example commit messages for proposed changes follow.

```text
feat(CafeDesk): add new menu items
test(CafeDesk): cover quantity overflow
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
- [ ] Keep each line tied to the price used at purchase. Reprinting a receipt must not add a second sale.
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

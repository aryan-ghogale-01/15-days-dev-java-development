# CafeDesk manual checks

Run [the build commands](../README.md#compilation-instructions). Start a fresh process for each row. For file changes use a disposable project copy and restore the original after each run.

Enter values in sequence, pressing Enter after each arrow-separated value. A blank means a space. Check the expected fragments in order except for unordered overview rows. The status records a scripted replay on Linux with OpenJDK 17. Spacing and machine-local dates may vary.

| ID | Scenario | Preconditions | Steps | Input | Expected fragments | Verification |
|---|---|---|---|---|---|---|
| CA01 | Mixed order | Fresh session | Enter sequence and check mixed order | 2 → 1 → 2 → 2 → 7 → 1 → 5 → 1 → 7 | CafeDesk receipt • 51.00 • Total INR 71.00 | Passed (replay) |
| CA02 | Sections | Fresh session | Enter sequence and check sections | 1 → 7 | Beverages • Snacks • Desserts • Mango Tart | Passed (replay) |
| CA03 | Unknown product | Fresh session | Enter sequence and check unknown product | 2 → 99 → 7 | Item not found | Passed (replay) |
| CA04 | Unavailable | Fresh session | Enter sequence and check unavailable | 2 → 15 → 7 | Sold out. | Passed (replay) |
| CA05 | Quantity limits | Fresh session | Enter sequence and check quantity limits | 2 → 1 → -1 → 0 → 1000 → 999 → 3 → 7 | Enter a whole number • Total INR 25474.50 | Passed (replay) |
| CA06 | Remove | Fresh session | Enter sequence and check remove | 2 → 2 → 1 → 4 → 1 → 1 → 3 → 7 | Line removed • Order is empty | Passed (replay) |
| CA07 | Keep | Fresh session | Enter sequence and check keep | 2 → 2 → 1 → 4 → 1 → 2 → 3 → 7 | Line kept • Total INR 45.00 | Passed (replay) |
| CA08 | Empty bill | Fresh session | Enter sequence and check empty bill | 5 → 7 | Cannot bill an empty order | Passed (replay) |
| CA09 | Empty removal | Fresh session | Enter sequence and check empty removal | 4 → 7 | Order is empty | Passed (replay) |
| CA10 | Repeated product | Fresh session | Enter sequence and check repeated product | 2 → 1 → 1 → 2 → 1 → 2 → 3 → 7 | Total INR 76.50 | Passed (replay) |
| CA11 | Closed order | Fresh session | Enter sequence and check closed order | 2 → 1 → 1 → 5 → 1 → 2 → 7 | BILLED • Already billed | Passed (replay) |
| CA12 | Replace | Fresh session | Enter sequence and check replace | 2 → 1 → 1 → 6 → 1 → 3 → 7 | Started order #2 • Order is empty | Passed (replay) |
| CA13 | Keep current | Fresh session | Enter sequence and check keep current | 2 → 1 → 1 → 6 → 2 → 3 → 7 | Order #1 \| OPEN • Total INR 25.50 | Passed (replay) |
| CA14 | Bad line | Fresh session | Enter sequence and check bad line | 2 → 1 → 1 → 4 → 2 → 1 → 1 → 7 | Enter a whole number • Line removed | Passed (replay) |
| CA15 | Cancel bill | Fresh session | Enter sequence and check cancel bill | 2 → 1 → 1 → 5 → 2 → 3 → 7 | Order #1 \| OPEN | Passed (replay) |
| CA16 | Menu recovery | Fresh session | Enter sequence and check menu recovery | x → 0 → 99 → 7 | Enter a whole number • Goodbye. | Passed (replay) |
| CA17 | End of input | Close standard input at menu | Launch and inspect output | None | Input closed. Goodbye. | Passed (replay) |
| CA18 | Exit | Fresh session | Enter sequence and check exit | 7 | Goodbye. | Passed (replay) |

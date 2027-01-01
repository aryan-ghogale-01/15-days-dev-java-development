Software Engineering | Notes on regression testing

A team adjusts a parser to accept a new date format. The change succeeds on new examples but alters how earlier reports interpret ambiguous dates.

The first distinction is between the number of formats covered by tests and the number of test methods. They answer different questions. A regression test captures an observed failure with a small input and an explicit expectation. Naming the business rule makes later failures easier to interpret.

Consider a leap day in two different formats. How would that affect the number of formats covered by tests? State the assumption that makes the original comparison meaningful, and describe what happens if that assumption no longer holds.

For a short exercise, draw two columns on paper. In the first, describe what you expect before changing the order in which formats are tried. In the second, record what actually happens. Repeat the comparison with the starting conditions restored. A disagreement is useful evidence when the observations can be traced back to a particular step.

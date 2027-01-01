Java Programming | Notes on Java collections

A Java application reads attendance events and prints a roster of distinct students. A list preserves duplicate arrivals while a set removes repeated identifiers.

The first distinction is between the number of distinct student keys and the number of check-in events. They answer different questions. A Java hash map can link every student to an event count. Iteration order depends on the chosen collection, so a sorted report needs an explicit rule.

Consider a student who checks in twice. How would that affect the number of distinct student keys? State the assumption that makes the original comparison meaningful, and describe what happens if that assumption no longer holds.

In a practical demonstration, vary the fraction of duplicate keys while keeping the other conditions fixed. Write a prediction before the first observation. Compare it with the evidence and explain why a different starting point might reverse the apparent result. Clear notes are particularly useful when two groups disagree about interpretation.

![CafeDesk banner](assets/banner.svg)

# CafeDesk

**Cafe ordering and billing**

![Java, JDK 17, Windows, Linux and macOS](assets/badges.svg)

## Table of Contents

- [Project Overview](#project-overview) · [Problem Statement](#problem-statement) · [Project Objectives](#project-objectives)
- [Real-World Applications](#real-world-applications) · [Learning Outcomes](#learning-outcomes) · [Technology Stack](#technology-stack)
- [Core Java Concepts](#core-java-concepts) · [System Architecture](#system-architecture) · [Application Workflow](#application-workflow)
- [UML Class Diagram](#uml-class-diagram) · [Data Models](#data-models) · [Project Folder Structure](#project-folder-structure)
- [File-by-File Explanation](#file-by-file-explanation) · [Existing Features](#existing-features) · [Installation Guide](#installation-guide)
- [Compilation Instructions](#compilation-instructions) · [IDE Setup](#ide-setup) · [How to Use](#how-to-use)
- [Sample Input and Output](#sample-input-and-output) · [Algorithms and Business Logic](#algorithms-and-business-logic) · [Java Collections Usage](#java-collections-usage)
- [Time and Space Complexity](#time-and-space-complexity) · [Sample Data](#sample-data) · [Exception Handling](#exception-handling)
- [Testing Instructions](#testing-instructions) · [Contribution Opportunities](#contribution-opportunities) · [Future Enhancements](#future-enhancements)
- [Known Limitations](#known-limitations) · [Troubleshooting](#troubleshooting) · [Frequently Asked Questions](#frequently-asked-questions)
- [Contributing](#contributing) · [Learning Resources](#learning-resources) · [Acknowledgements](#acknowledgements)

## Project Overview

A cafe counter handles repeated requests for the same drink. CafeDesk keeps every addition as a separate line so the cashier can check quantities, correct mistakes and print a receipt for the current order. Build an order, check line totals and print a receipt.

## Problem Statement

A product number identifies a menu entry but cannot distinguish two separate requests for tea. Use one-based order line numbers for removal and calculate the amount from the remaining lines.

## Project Objectives

- Display price and availability before ordering
- Make removal reversible until confirmed
- Verify totals before starting the next order

## Real-World Applications

Canteen checkout training, small pop-up stalls and receipt arithmetic exercises.

## Learning Outcomes

Model the difference between a product and an order line, practice exact decimal arithmetic and trace the life of an order.

## Technology Stack

| Technology | Purpose | Usage |
|---|---|---|
| Core Java 17 | Application logic | CafeService |
| Scanner | Terminal input | Read complete lines before parsing |
| BigDecimal | Domain logic | Preserve paise when multiplying prices and summing lines |
| Java Collections | Session storage | ArrayList&lt;MenuItem&gt; and ArrayList&lt;OrderItem&gt; |

## Core Java Concepts

Constructors assemble the objects below. Private fields keep record state inside each model. CafeService uses the collections described below to coordinate changes. InputHelper catches numeric conversion errors and repeats the prompt.

```java
return item.getPrice().multiply(BigDecimal.valueOf(quantity));
```

Each subtotal equals unit price × quantity. The bill is the sum of subtotals. Two teas at 25.50 plus a samosa at 20.00 cost 51.00 + 20.00 = 71.00 INR. No tax or discount is applied.

## System Architecture

Main owns the Scanner and dispatches numbered actions. InputHelper supplies validated values. CafeService reads those values, finds or creates domain objects and prints a response. The CSV is a reference fixture. The service creates the initial objects in Java. Editing or removing this file has no effect on startup.

- `MenuItem` — One priced entry on the cafe menu.
- `OrderItem` — A single line of the current order.
- `Order` — One customer order, editable until billed.

## Application Workflow

```mermaid
flowchart TD
    A[Open order] --> B[Browse menu]
    B --> C{Available item}
    C -->|No| B
    C -->|Yes| D[Add quantity]
    D --> E[Review or remove lines]
    E --> F{Confirm bill}
    F -->|No| E
    F -->|Yes| G[Print receipt and lock order]
    G --> H[Start next order]
```

## UML Class Diagram

```mermaid
classDiagram
    direction TB
    Main --> CafeService : runs
    Main --> InputHelper : creates
    class Main {
        +main() void
    }
    class MenuItem {
        -int id
        -String name
        -String category
        -BigDecimal price
        -boolean available
    }
    class Order {
        -int id
        -ArrayList lines
        -String status
        +size() int
        +add() void
        +remove() void
        +line() OrderItem
        +total() BigDecimal
        +bill() void
    }
    class OrderItem {
        -MenuItem item
        -int quantity
        +subtotal() BigDecimal
    }
    class CafeService {
        -InputHelper in
        -ArrayList menu
        -Order order
        +menu() void
        +add() void
        +show() void
        +remove() void
        +receipt() void
        +start() void
    }
    class InputHelper {
        -Scanner scanner
        +text() String
        +number() int
    }
    CafeService --> MenuItem : offers
    CafeService --> Order : manages
    Order *-- OrderItem : contains
    OrderItem --> MenuItem : references
    CafeService --> InputHelper : reads
```

Methods show names and return types. Parameters, constructors and simple getters are omitted for readability. Collection element types appear in the tables below.

## Data Models

| Class | Field | Java type | Meaning | Example |
|---|---|---|---|---|
| MenuItem | id | `int` | Item number | 1 |
| MenuItem | name | `String` | Display name | Masala Chai |
| MenuItem | category | `String` | Menu section | Beverages |
| MenuItem | price | `BigDecimal` | Unit INR | 25.50 |
| MenuItem | available | `boolean` | Can be ordered | true |
| OrderItem | item | `MenuItem` | Ordered product | Masala Chai |
| OrderItem | quantity | `int` | Units | 2 |
| Order | id | `int` | Order number | 1 |
| Order | lines | `ArrayList<OrderItem>` | Purchased items | Two teas |
| Order | status | `String` | Billing state | OPEN |

## Project Folder Structure

```text
CafeDesk/
    src/Main.java
    src/model/MenuItem.java
    src/model/Order.java
    src/model/OrderItem.java
    src/service/CafeService.java
    src/util/InputHelper.java
    data/sample_data.csv
    assets/banner.svg
    assets/badges.svg
    tests/TEST_CASES.md
    CONTRIBUTING.md
    README.md
    .gitignore
```

## File-by-File Explanation

| File | Responsibility |
|---|---|
| [src/Main.java](src/Main.java) | Runs the CafeDesk terminal session. |
| [src/model/MenuItem.java](src/model/MenuItem.java) | One priced entry on the cafe menu. |
| [src/model/Order.java](src/model/Order.java) | One customer order, editable until billed. |
| [src/model/OrderItem.java](src/model/OrderItem.java) | A single line of the current order. |
| [src/service/CafeService.java](src/service/CafeService.java) | Build an order, check line totals and print a receipt. |
| [src/util/InputHelper.java](src/util/InputHelper.java) | Reads whole lines so numeric input never leaves a newline behind. |
| [data/sample_data.csv](data/sample_data.csv) | Fifteen menu entries. Mango Tart is marked unavailable so that the sold-out path is reproducible. |
| [assets/banner.svg](assets/banner.svg) | Local project artwork. |
| [assets/badges.svg](assets/badges.svg) | Local technology and platform badges. |
| [tests/TEST_CASES.md](tests/TEST_CASES.md) | Manual scripts and recorded verification. |
| [CONTRIBUTING.md](CONTRIBUTING.md) | Proposals, conventions and review process. |
| [README.md](README.md) | Build and application guide. |
| [.gitignore](.gitignore) | Local build and editor exclusions. |

## Existing Features

- View menu
- Add item to order
- View current order
- Remove item
- Generate bill
- Start new order

Build an order, check line totals and print a receipt. Records created during a run live in memory.

## Installation Guide

Install Git and a full JDK 17 distribution, including the compiler. Open a new terminal after installation.

- **Windows** — Add the JDK bin directory to Path in Environment Variables. Open PowerShell and use `where.exe javac` to check resolution.
- **Linux** — Install the JDK 17 development package for your distribution. Check `command -v javac` in a shell.
- **macOS** — Install a JDK 17 package for your processor. Use `/usr/libexec/java_home -v 17` to locate it and put its bin directory on PATH.

Both version checks should identify Java 17. Run these commands from your development directory.

```sh
java -version
javac -version
git clone https://github.com/jitacm/15-days-dev-java-development.git
cd 15-days-dev-java-development
cd CafeDesk
```

## Compilation Instructions

Run from the folder containing src and data. The compiler finds imported sources under src and creates out for compiled classes. Main uses the default package. Classes in model, service and util compile into matching subdirectories.

```sh
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

For a stricter build, run the following before testing.

```sh
javac --release 17 -Xlint:all -d out -sourcepath src src/Main.java
java -cp out Main
```

## IDE Setup

An IDE is optional. Use CafeDesk as the working directory in every run configuration.

- **IntelliJ IDEA** — Open the folder, set Project SDK to 17, mark src as Sources Root and run Main.
- **Eclipse** — Create a Java project from this existing folder, select JavaSE-17, add src to the build path and run Main as a Java Application.
- **VS Code** — Open the folder with Java language support, configure a Java 17 runtime and run Main.java or use the integrated terminal.

## How to Use

| Choice | Action | What to enter or expect |
|---|---|---|
| 1 | View menu | Browse 15 entries across beverages, snacks and desserts. |
| 2 | Add item to order | Enter an available menu ID and a quantity from 1 through 999. |
| 3 | View current order | Inspect line numbers, prices, subtotals and the order total. |
| 4 | Remove item | Use the displayed line number and confirm with 1. Enter 2 to keep it. |
| 5 | Generate bill | Confirm with 1 to finalize a nonempty order. Use again to reprint. |
| 6 | Start new order | Replace the order with a new numbered tab. Confirm first if the old tab contains items. |
| 7 | Exit | End the session and discard in-memory changes. |


Use 1 to find Masala Chai. Enter 2, item 1 and quantity 2. Add item 7 with quantity 1. Check 3 for INR 71.00. Bill with 5 and confirm. Start another order with 6.

## Sample Input and Output

<details>
<summary>Successful session and menu error recovery on JDK 17</summary>

Input lines

```text
2
1
2
2
7
1
5
1
7
```

Terminal output with input echo disabled

```text
CafeDesk | Cafe ordering and billing
Build an order, check line totals and print a receipt.
Session data clears on exit.

-- Main menu --
1. View menu
2. Add item to order
3. View current order
4. Remove item
5. Generate bill
6. Start new order
7. Exit
Choice: Item ID: Quantity: Added 2 x Masala Chai

-- Main menu --
1. View menu
2. Add item to order
3. View current order
4. Remove item
5. Generate bill
6. Start new order
7. Exit
Choice: Item ID: Quantity: Added 1 x Samosa

-- Main menu --
1. View menu
2. Add item to order
3. View current order
4. Remove item
5. Generate bill
6. Start new order
7. Exit
Choice: Finalize bill? 1 Yes / 2 No: -- CafeDesk receipt --
Order #1 | BILLED
Line  Item                   Qty      Unit     Subtotal
1     Masala Chai              2     25.50        51.00
2     Samosa                   1     20.00        20.00
Total INR 71.00

-- Main menu --
1. View menu
2. Add item to order
3. View current order
4. Remove item
5. Generate bill
6. Start new order
7. Exit
Choice: Goodbye.
```

Input lines

```text
x
0
99
7
```

Terminal output with input echo disabled

```text
CafeDesk | Cafe ordering and billing
Build an order, check line totals and print a receipt.
Session data clears on exit.

-- Main menu --
1. View menu
2. Add item to order
3. View current order
4. Remove item
5. Generate bill
6. Start new order
7. Exit
Choice: Enter a whole number from 1 to 7.
Choice: Enter a whole number from 1 to 7.
Choice: Enter a whole number from 1 to 7.
Choice: Goodbye.
```
</details>

## Algorithms and Business Logic

Each subtotal equals unit price × quantity. The bill is the sum of subtotals. Two teas at 25.50 plus a samosa at 20.00 cost 51.00 + 20.00 = 71.00 INR. No tax or discount is applied.

## Java Collections Usage

| Collection | Operations and rationale |
|---|---|
| `ArrayList<MenuItem> and ArrayList<OrderItem>` | Menu iteration preserves section order. Indexed access maps a displayed line to a stored item, while removal shifts later lines. |

## Time and Space Complexity

For m menu items and l lines, lookup takes O(m), append amortized O(1), removal O(l) including shifts, and display or billing O(l). Live storage is O(m + l). These estimates assume bounded field lengths and exclude terminal waiting time.

## Sample Data

Fifteen menu entries. Mango Tart is marked unavailable so that the sold-out path is reproducible.

[Sample CSV](data/sample_data.csv) uses the following header and first record.

```csv
id,name,category,price,available
1,Masala Chai,Beverages,25.50,true
```

The CSV is a reference fixture. The service creates the initial objects in Java. Editing or removing this file has no effect on startup. Changes entered through the terminal are never written back.

## Exception Handling

Unknown IDs, unavailable items and empty bills are refused. Negative quantities are retried. A finalized order cannot be edited. Blank input is retried. Nonnumeric menu entries and out-of-range choices produce a range hint. Closing standard input ends the session cleanly.

## Testing Instructions

Build with the strict command and launch Main in a fresh process for each row of [the test matrix](tests/TEST_CASES.md). Follow the input order and compare the result with the expected fragments. Record the OS, JDK and any differences. Restart to restore the original sample records.

## Contribution Opportunities

See [the contribution catalogue](CONTRIBUTING.md#contribution-catalogue) for feature behavior, suggested files, OOP, validation, collection design, file handling, performance, testing and documentation work.

- Expand the menu during service.
- Retire an item without breaking pending bills.
- Switch sold-out items back into stock.
- Make menu browsing easier by section.

## Future Enhancements

Separate tabs could support table service, coupons, loyalty balances and end-of-shift totals.

## Known Limitations

There is one current order. Replacing it discards the previous receipt. There is no payment processing.

## Troubleshooting

| Symptom | Resolution |
|---|---|
| java not recognized | Put the JDK bin directory on PATH and reopen the terminal. |
| javac not recognized | Install a full JDK and check which compiler the shell selects. |
| Package cannot be found | Match the package name and folder case. Compile from the project root with -sourcepath src. |
| ClassNotFoundException | Recompile and run java -cp out Main from the same directory. |
| File path error | The CSV is a reference fixture. The service creates the initial objects in Java. Editing or removing this file has no effect on startup. |
| Input repeats | Unknown IDs, unavailable items and empty bills are refused. Negative quantities are retried. A finalized order cannot be edited. |

## Frequently Asked Questions

**Why does entering item 1 twice produce two lines?**

Each addition is a separate request, so either line can be removed independently.

**Can the bill be reprinted?**

Yes. Use option 5 again before replacing the order.

## Contributing

Use [CONTRIBUTING.md](CONTRIBUTING.md) for the fork workflow, coding practices and review checklist. Multiple ideas and improvements across projects are welcome. Your pull request is your submission.

## Learning Resources

- [Java 17 documentation](https://docs.oracle.com/en/java/javase/17/)
- [Java Collections API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/package-summary.html)
- [Objects and classes](https://docs.oracle.com/javase/tutorial/java/concepts/)
- [Files and paths](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/nio/file/Files.html)

## Acknowledgements

JIT ACM Student Chapter · 15 Days Dev Challenge 2026. The Java SE documentation and Java Tutorials are useful references for the programming concepts in this project.

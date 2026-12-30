![SeatLock illustration](assets/images/seatlock-banner.png)

# SeatLock

**Reserve seats and inspect the boarding queue**

![Java 21 · Concurrency and FIFO queues · Intermediate to Advanced](assets/images/stack.svg)

[Build](#compilation-and-execution) · [Menu](#how-to-use) · [Algorithms](#algorithms-and-business-logic) · [Tests](#testing-instructions) · [Contributing](CONTRIBUTING.md)

## Project overview

A booking clerk can inspect a coach, issue a PNR, review a queue and cancel a booking. A separate demonstration lets a class watch five simultaneous requests compete for a single seat.

## Problem statement

Checking availability and assigning a seat in separate operations can confirm the same place twice. Cancellation has a similar risk when a new request arrives while an existing passenger waits. The service must make both decisions under the same monitor.

## Project objectives

Keep one active passenger per seat. Preserve request order across restarts. Demonstrate a race without changing any timetable records.

## Real-world applications

Comparable allocation rules appear in railway booking, limited workshop registration and time-slot scheduling. The printed departures are fictional.

## Learning outcomes

Follow the monitor boundary in Bookings.book and Bookings.cancel. Contrast the ordering guaranteed by a FIFO queue with the unpredictable order in which workers acquire a monitor.

## Technology stack

| Technology | Purpose | Implementation |
|---|---|---|
| Java 21 | Standalone terminal | Main delegates to ConsoleUI |
| ExecutorService | Run competing tasks | Race.run uses five workers and a barrier |
| LocalDate and LocalTime | Represent the timetable | A request must match the published journey date |
| Java file I/O | Local data | Timetable and request journal |

## Core Java concepts

Bookings owns a seat array and waiting queue for each train. Ticket.change replaces a reservation record. Race constructs a separate Bookings object without a file store. Try-with-resources closes the executor after the futures complete.

## System architecture

```mermaid
flowchart TD
    User[Terminal] --> Main --> ConsoleUI
    ConsoleUI --> Input
    ConsoleUI --> Bookings
    Bookings --> Model["Train, Ticket"]
    Bookings --> Store --> Journal[Reservation events]
    Bookings --> Schedule[Train CSV]
    ConsoleUI --> Race --> Bookings
```

Main launches ConsoleUI. Input reads complete lines and validates numeric menu choices. The console invokes Bookings and presents the results. The domain records below carry the data across those boundaries.

## Application workflow

```mermaid
flowchart TD
A[Select train and date] --> B[Enter synchronized booking]
B --> C{Vacancy}
C -->|Yes| D[Confirm first free seat]
C -->|No| E[Append PNR to queue]
D --> F[Cancel confirmed PNR]
F --> G{Waiters}
G -->|Yes| H[Promote queue head]
G -->|No| I[Release seat]
E --> J[Cancel waiting PNR]
```

## UML class diagram

```mermaid
classDiagram
direction TB
class Main {
    +main()
}
class Ticket {
    +String pnr
    +String train
    +String name
    +int age
    +String phone
    +int seat
    +Status status
    +change()
}
class Train {
    +String id
    +String name
    +String from
    +String to
    +LocalDate date
    +LocalTime departure
    +LocalTime arrival
    +int capacity
}
class Bookings {
    -Map timetable
    -Map tickets
    -Map seats
    -Map queues
    -Store store
    +trains()
    +train()
    +find()
    +waiting()
    +layout()
    +book()
    +cancel()
}
class Race {
    +run()
}
class ConsoleUI {
    -Input in
    -Bookings desk
    +run()
}
class Input {
    -Scanner scanner
    +read()
    +text()
    +id()
    +number()
    +confirm()
}
class Store {
    -Path file
    -List rows
    +lock()
    +entries()
    +append()
}
Main --> ConsoleUI
ConsoleUI --> Input
ConsoleUI --> Bookings
Bookings --> Train
Bookings --> Ticket
Bookings --> Store
ConsoleUI --> Race
Race ..> Bookings
Main ..> Store
```

Selected fields and operations are shown. Parameters, nested types and generic arguments are abbreviated.

## Data models

Train capacity sets the length of a seat array. Ticket.train is the timetable key. Ticket.Status is CONFIRMED, WAITLISTED or CANCELLED. Seat zero means there is no assigned place. The journey date is obtained from the train.

| Record | Component | Type |
|---|---|---|
| Ticket | pnr | `String` |
| Ticket | train | `String` |
| Ticket | name | `String` |
| Ticket | age | `int` |
| Ticket | phone | `String` |
| Ticket | seat | `int` |
| Ticket | status | `Status` |
| Train | id | `String` |
| Train | name | `String` |
| Train | from | `String` |
| Train | to | `String` |
| Train | date | `LocalDate` |
| Train | departure | `LocalTime` |
| Train | arrival | `LocalTime` |
| Train | capacity | `int` |

## Project directory structure

```text
SeatLock/
.gitignore
CONTRIBUTING.md
README.md
assets/
    images/
        seatlock-banner.png
        stack.svg
data/
    requests.csv
    trains.csv
docs/
    session.md
output/
    .gitkeep
sources.txt
src/
    Main.java
    models/
        Ticket.java
        Train.java
    services/
        Bookings.java
        Race.java
    ui/
        ConsoleUI.java
    utils/
        Input.java
        Store.java
tests/
    Checks.java
```

## File-by-file guide

| Source file | Responsibility |
|---|---|
| [Main.java](src/Main.java) | Set locale, open the terminal session and handle startup errors. |
| [Ticket.java](src/models/Ticket.java) | Seat zero denotes an unassigned request. |
| [Train.java](src/models/Train.java) | Fictional route with a fixed departure date and capacity. |
| [Bookings.java](src/services/Bookings.java) | A single monitor protects allocation, queue promotion and journal publication. |
| [Race.java](src/services/Race.java) | Five workers meet at a barrier before booking on a private one-seat train. |
| [ConsoleUI.java](src/ui/ConsoleUI.java) | Render the console, prompt for values and dispatch validated menu choices. |
| [Input.java](src/utils/Input.java) | Line-oriented prompts shared by the menu and its actions. |
| [Store.java](src/utils/Store.java) | Keep the original samples separate and publish complete journals by atomic replacement. |
| [Checks.java](tests/Checks.java) | Standalone regression checks in a temporary workspace. |

## Implemented features

- **View Available Trains** — Find a train number and scheduled date. Note departure and arrival times.
- **Check Seat Availability** — Enter 101 to see a full train or 102 to see vacancies. A04 means free seat four. XX marks an occupant.
- **Book Ticket** — Enter a train, passenger name, age, ten-digit phone and the displayed date. Save the assigned PNR and position if waiting.
- **Search Reservation** — Enter a PNR such as P1021 to read the current status and seat or queue position.
- **Cancel Ticket** — Review the PNR, then confirm with y. Watch for the promoted passenger or a released seat.
- **View Waiting List** — Enter the train number to see active waiting PNRs in order.
- **Run Concurrent Booking Simulation** — Watch five tasks meet at a barrier. Check the total confirmed and waiting after all tasks finish.

## Prerequisites

Use a JDK 21 installation with java and javac on PATH. Run `java -version` and `javac -version` in a terminal. Use Windows PowerShell or Command Prompt, a Linux shell or macOS Terminal. Git is needed for cloning. IntelliJ IDEA, VS Code and Eclipse are optional.

## Installation guide

```sh
git clone https://github.com/jitacm/15-days-dev-java-development.git
cd 15-days-dev-java-development
cd SeatLock
```

For the ZIP distribution, extract the archive, open a terminal in the directory containing the five folders and run `cd SeatLock`. Check that `sources.txt`, `src` and `data` are visible.

## Compilation and execution

**Windows PowerShell**

```powershell
javac -encoding UTF-8 -d out "@sources.txt"
java -cp out Main
```

**Windows Command Prompt, Linux and macOS**

```sh
javac -encoding UTF-8 -d out @sources.txt
java -cp out Main
```

The argument file names every application source. The compiler creates out with classes in matching packages. Main is in the default package. Launch from the project directory so data resolves correctly.

## IDE setup

Set the working directory to SeatLock and select JDK 21.

- **IntelliJ IDEA** — Open the project folder, mark src as Sources Root and run Main.
- **VS Code** — Use Java language support to run src/Main.java or use the terminal commands above.
- **Eclipse** — Create a Java project from this location, set src as a source folder, choose JavaSE-21 and run Main as a Java Application.

## How to use

Press Enter after each value. After each operation the menu returns. At confirmation prompts only y or Y accepts.

| Number | Command | Procedure |
|---|---|---|
| 1 | View Available Trains | Find a train number and scheduled date. Note departure and arrival times. |
| 2 | Check Seat Availability | Enter 101 to see a full train or 102 to see vacancies. A04 means free seat four. XX marks an occupant. |
| 3 | Book Ticket | Enter a train, passenger name, age, ten-digit phone and the displayed date. Save the assigned PNR and position if waiting. |
| 4 | Search Reservation | Enter a PNR such as P1021 to read the current status and seat or queue position. |
| 5 | Cancel Ticket | Review the PNR, then confirm with y. Watch for the promoted passenger or a released seat. |
| 6 | View Waiting List | Enter the train number to see active waiting PNRs in order. |
| 7 | Run Concurrent Booking Simulation | Watch five tasks meet at a barrier. Check the total confirmed and waiting after all tasks finish. |
| 8 | Exit | Return to the terminal. |

## Sample input and output

[Full input and captured terminal session](docs/session.md). Here are selected output blocks with repeated menus removed. Redirected input does not echo. Timing and local timestamps vary.

```text
Choice: Enter an integer from 1 to 8.
Choice: PNR: Action declined: Unknown PNR.

Choice: No.  Service           Route                  Date       Times        Seats
101  Sunrise Local     Nagpur-Wardha          2027-01-04 07:15-08:45  20
102  Harbour Link      Pune-Mumbai            2027-01-05 09:00-12:20  24
103  Plateau Rider     Indore-Bhopal          2027-01-06 11:30-15:10  28
104  Lake Express      Jaipur-Udaipur         2027-01-07 08:00-15:00  32
105  Valley Mail       Nashik-Surat           2027-01-08 12:45-18:50  40

Choice: Train: Seats 20 | Free 0 | Reserved 20 | Waiting 2
Axx available, XX occupied
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX]

Choice: Train: Scheduled 2027-01-04
Name: Age: Contact: Date YYYY-MM-DD: P1026 | Raj | 21 | 0000000001
Train 101 | 2027-01-04 | WAITLISTED
Position 3

Choice: PNR: P1026 | Raj | 21 | 0000000001
Train 101 | 2027-01-04 | WAITLISTED
Position 3

Choice: PNR: P1001 | Guest 1 | 20 | 0000000000
Train 101 | 2027-01-04 | CONFIRMED
Seat A01
Cancel ticket [y/N]: Cancelled. Promoted P1021

Choice: Train:   1  P1022  Guest 22
  2  P1026  Raj

Choice: Isolated simulation | one seat
Rider 1      P1002   WAITLISTED
Rider 2      P1003   WAITLISTED
Rider 3      P1004   WAITLISTED
Rider 4      P1005   WAITLISTED
Rider 5      P1001   CONFIRMED
Confirmed 1 | Waiting 4

Choice: Goodbye.
```

## Algorithms and business logic

A synchronized call chooses the first null slot. Requests that cannot fit join the tail. Cancellation removes a waiting PNR directly or transfers a confirmed seat to the queue head. The monitor covers the journal write and the state change. A cancelled PNR stays in the lookup table. The simulation starts five tasks together but the winner can vary.

```text
lock the booking service
    validate train and date
    locate the first free seat
    persist request if this is a live booking
    assign the seat or enqueue the PNR
on cancellation under the same lock
    remove a waiting request or fill the released seat from the head
```

## Java collections usage

A HashMap indexes tickets. A String array stores each coach. A LinkedList implements Queue for constant-time insertion and head removal. The displayed waiting position comes from a snapshot.

## Time and space complexity

For s seats, w waiters and j journal rows, lookup averages O(1), allocation scans O(s) and removing an arbitrary waiter takes O(w). A persisted change adds O(j) copying and disk work. Retained space is O(j + total seats). Replaying many waiting cancellations can take quadratic time.

## Sample data

The five rows of trains.csv contain number, name, source, destination, date, departure, arrival and capacity. requests.csv has 25 initial bookings. B rows store PNR, train, name, age, contact and date. C rows store a PNR. Both use headerless comma-separated UTF-8 values.

Example from [trains.csv](data/trains.csv)

```text
101,Sunrise Local,Nagpur,Wardha,2027-01-04,07:15,08:45,20
102,Harbour Link,Pune,Mumbai,2027-01-05,09:00,12:20,24
103,Plateau Rider,Indore,Bhopal,2027-01-06,11:30,15:10,28
```

## File storage and persistence

After a live change output/requests.csv supersedes the sample. Startup replays bookings and cancellations in sequence to reconstruct seats and waiting order. Keep the timetable stable during replay. Atomic replacement and a session lock protect the journal. Race uses no file and its PNRs are local to that run.

## Input validation

Use age 1 through 120, ten contact digits, a comma-free name and the exact YYYY-MM-DD date. Dates belong to the fictional schedule and are independent of today's date.

## Exception handling

Unknown trains, mismatched dates and already cancelled PNRs are rejected. A second process cannot open the same desk concurrently. An invalid journal stops startup.

## Testing instructions

Compile the application first. Run these commands in the same folder. Checks uses temporary files for writes and leaves the examples intact. A failed assertion exits with an error.

```sh
javac -encoding UTF-8 -cp out -d out tests/Checks.java
java -cp out Checks
```

For manual verification, use a fresh copy for each sequence and compare the output with the expected observation. Enter means a blank line.

| Input sequence | Expected observation |
|---|---|
| 2 → 101 | Twenty seats are reserved and two passengers wait. |
| 5 → P1001 → y → 4 → P1021 | P1021 moves to A01. A restart retains that promotion. |


[Full terminal replay](docs/session.md)

## Troubleshooting

| Symptom | What to check |
|---|---|
| Command unavailable | Set JAVA_HOME to the JDK 21 root and add its bin folder to PATH. Reopen the terminal. |
| Compilation error | Check javac -version and use the supplied sources.txt. Quote the argument file in PowerShell. |
| Main cannot load | Compile before running and pass out as the classpath from SeatLock. |
| Missing data | Check the working directory, spelling and case of the input paths. Restore original fixtures from a clean copy. |
| Permission error | Use a readable project copy in a writable local folder. Close processes holding the same output files. |
| Input rejected | Use age 1 through 120, ten contact digits, a comma-free name and the exact YYYY-MM-DD date. Dates belong to the fictional schedule and are independent of today's date. |

## Frequently asked questions

**Why does a different rider win each time?**

Scheduling controls lock acquisition. The guarantee is one confirmed passenger.

**Can a simulation PNR be searched later?**

The race runs in a separate desk. Its identifiers never refer to new live bookings.

## Contributing

Read the [development and review workflow](CONTRIBUTING.md).

## Learning resources

[Java 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/) · [Collections](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/package-summary.html) · [Java learning guides](https://dev.java/learn/) · [Project API reference](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ExecutorService.html)

## Acknowledgements

JIT ACM Student Chapter · 15 Days Dev Challenge 2026 · Java Development Domain

# SeatLock terminal replay

Use a fresh project copy with the supplied data and an empty output folder. Run Main and enter the following lines. Blank lines mean press Enter. The first entry tests recovery from invalid menu input.

```text
z
4
X
1
2
101
3
101
Raj
21
0000000001
2027-01-04
4
P1026
5
P1001
y
6
101
7
8
```

## Captured output

Standard input was redirected, so prompts may share a line. The project root is shown as a dot where applicable. Durations, timestamps and worker order can vary.

```text
Local demonstration data loaded.
SeatLock | Reserve seats and inspect the boarding queue

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: Enter an integer from 1 to 8.
Choice: PNR: Action declined: Unknown PNR.

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: No.  Service           Route                  Date       Times        Seats
101  Sunrise Local     Nagpur-Wardha          2027-01-04 07:15-08:45  20
102  Harbour Link      Pune-Mumbai            2027-01-05 09:00-12:20  24
103  Plateau Rider     Indore-Bhopal          2027-01-06 11:30-15:10  28
104  Lake Express      Jaipur-Udaipur         2027-01-07 08:00-15:00  32
105  Valley Mail       Nashik-Surat           2027-01-08 12:45-18:50  40

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: Train: Seats 20 | Free 0 | Reserved 20 | Waiting 2
Axx available, XX occupied
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 
[ XX] [ XX] [ XX] [ XX] 


-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: Train: Scheduled 2027-01-04
Name: Age: Contact: Date YYYY-MM-DD: P1026 | Raj | 21 | 0000000001
Train 101 | 2027-01-04 | WAITLISTED
Position 3

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: PNR: P1026 | Raj | 21 | 0000000001
Train 101 | 2027-01-04 | WAITLISTED
Position 3

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: PNR: P1001 | Guest 1 | 20 | 0000000000
Train 101 | 2027-01-04 | CONFIRMED
Seat A01
Cancel ticket [y/N]: Cancelled. Promoted P1021

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: Train:   1  P1022  Guest 22
  2  P1026  Raj

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: Isolated simulation | one seat
Rider 1      P1002   WAITLISTED
Rider 2      P1003   WAITLISTED
Rider 3      P1004   WAITLISTED
Rider 4      P1005   WAITLISTED
Rider 5      P1001   CONFIRMED
Confirmed 1 | Waiting 4

-- SeatLock --
1. View Available Trains
2. Check Seat Availability
3. Book Ticket
4. Search Reservation
5. Cancel Ticket
6. View Waiting List
7. Run Concurrent Booking Simulation
8. Exit
Choice: Goodbye.
```

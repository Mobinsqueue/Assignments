# Seat Reservation System: Design

## Purpose
A Java Swing application for a 30-seat theater. Users can view, reserve,
cancel and search seats, and see a summary. Reservations are saved to a file.

## Seat Information
```
Field           Type       Example
seatNumber      String     "2C"
category        String     "Premium"
price           double     25.00
reserved        boolean    true
customerName    String     "Alex" (empty if available)
```

## Classes
- Seat: stores one seat's data. reserve(name) returns false if the seat
  is taken or the name is blank. cancel() returns false if it isn't reserved.
- ReservationFrame (extends JFrame): the window and event handling.
- ReservationFile: loads and saves reservations.
- Main: starts the program.

## Seat Storage
A Seat[5][6] array. The first index is the row and the second is the
column (A-F), so seat 2C is seats[1][2]. Nested loops create all seats.

```
Rows    Category    Price
1-2     Premium     $25.00
3-4     Standard    $18.00
5       Economy     $12.00
```

## GUI Components
- A "SCREEN" label at the top
- 30 seat buttons in a 5 x 6 grid (green = available, red = reserved)
- Buttons for Reserve, Cancel, Search and Summary
- Pop-up boxes (JOptionPane) for input and messages

```
                    SCREEN

        1A    1B    1C    1D    1E    1F
        2A    2B    2C    2D    2E    2F
        3A    3B    3C    3D    3E    3F
        4A    4B    4C    4D    4E    4F
        5A    5B    5C    5D    5E    5F

        Reserve    Cancel    Search    Summary
```

## Reserve and Cancel
Reserve: ask for a seat number, check that it exists and is available, ask
for a name, reject a blank name, reserve, save, update the buttons, and show
the category and price.

Cancel: ask for a seat number, check that it exists and is reserved, clear
the name, save, and update the buttons.

Clicking a seat button shows that seat's details.

## Searching
The user enters a seat number or customer name. The program loops through all
seats, ignoring capital letters. A seat number shows that seat and its status,
and a name shows every seat reserved under it. If there is no match, it says
no match was found.

## File Format
data/reservations.txt has one line per reserved seat: seatNumber,customerName
Example: 2C,Alex
Each line is split at the first comma only.

## Exception Handling
- Missing file: start with all seats available
- Read or write error: show a message
- Bad line (no comma, unknown seat, blank name): skip it and warn the user

## Major Methods
- Seat: reserve, cancel, getters
- ReservationFrame: createSeats, findSeat, reserveSeat, cancelSeat,
  searchReservation, showSummary, refreshSeats
- ReservationFile: load, save
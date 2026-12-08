# Seat Reservation System: Pseudocode

## Create the seats and assign prices
```
for each row from 1 to 5
    if row is 1 or 2, category is Premium and price is 25
    else if row is 3 or 4, category is Standard and price is 18
    else category is Economy and price is 12
    for each letter from A to F
        make an available seat and put it in the grid
```

## Load reservations
```
if the file does not exist
    stop, all seats stay available
for each line in the file
    split the line at the first comma
    if there is no comma, or the seat is unknown, or the name is blank,
       or the seat is already reserved
        count it as a bad line and skip it
    else
        reserve that seat for that name
if there were bad lines, warn the user
if the file cannot be read, show an error message
```

## Refresh the screen
```
for each seat
    if reserved, color its button red
    else color its button green
```

## Reserve a seat
```
ask for a seat number
if the user cancels, stop
if the seat does not exist or is taken, show a message and stop
ask for the customer name
if the user cancels, stop
if the name is blank, show a message and stop
reserve the seat
save reservations
refresh the screen
show the seat category and price
```

## Cancel a reservation
```
ask for a seat number
if the user cancels, stop
if the seat does not exist or is not reserved, show a message and stop
clear the name and mark the seat available
save reservations
refresh the screen
```

## Search
```
ask for a seat number or name
if the user cancels or enters nothing, stop
for each seat
    if the seat number or customer name matches, ignoring capitals
        add the seat, customer, category, price and status to the results
if there are no results, say no match was found
else show the results
```

## Summary
```
set all counts and revenue to 0
for each seat
    add 1 to total
    if reserved
        add 1 to reserved and to that category's count
        add the price to revenue
available is total minus reserved
show all the numbers
```

## Save reservations
```
create the data folder if it is missing
open the file and replace its old contents
for each reserved seat
    write seat number, comma, customer name
close the file
if writing fails, tell the user the change was not saved
```
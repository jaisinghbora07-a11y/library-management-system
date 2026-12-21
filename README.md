# Library Management System

A menu-driven console application in Java for managing library books.

## Features
- View the inventory and search by ISBN, title or author
- Add new books or extra copies, and remove books
- Borrow and return books by member name
- Track available copies and current borrowers
- Block removal of books that are still on loan

## Requirements
Java 14 or newer

## How to Run
```bash
javac LibraryManagementSystem.java
java LibraryManagementSystem
```

## Menu
| Choice | Action |
|---|---|
| 1 | Show inventory |
| 2 | Search |
| 3 | Add book |
| 4 | Remove book |
| 5 | Borrow |
| 6 | Return |
| 0 | Exit |

Two sample books are preloaded (ISBN `101` and `102`).

## Limitations
Data is kept in memory and resets when the program exits.

## Possible Improvements
- Save data to a file or database
- Add due dates and late fines
- Build a graphical interface
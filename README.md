# Museum Ticket Booking System

## Project Title
Museum Ticket Booking System

---

## Team Members (with Roles)

| Roll No | Name | Role |
|--------|------|------|
| AM.SC.U4AIE25121 | Kosaraju Chihnitha | System Design, Validation, Visitor Module |
| AM.SC.U4AIE25118 | Keerthana Prasad | Admin Module, Schedule Management |
| AM.SC.U4AIE25141 | Nimma Jahnavi | Staff Module, Ticket Validation |
| AM.SC.U4AIE25158 | Penmetsa Tapasya | Testing, Input Handling, Documentation |

---

## Problem Description

Manual ticket booking in museums creates long queues and difficulty in managing seat availability and visitor records.

This project provides an automated Museum Ticket Booking System where:

- Admin adds date, time slot, and seat capacity
- Visitors view schedule and book tickets
- System updates seat availability automatically
- Staff validates tickets digitally at the entrance

---

## How to Run the Code

### Prerequisites
- Java JDK 8 or above
- Any IDE or terminal

### Steps

1. Keep all files in one folder:
   - Main.java
   - MuseumSystem.java
   - Admin.java
   - Visitor.java
   - Staff.java
   - ValidationHelper.java

2. Compile:
```
javac *.java
```

3. Run:
```
java Main
```

---

## Sample Input / Output (Actual Program Run)

### Admin Operations

```
=== Museum Ticket Booking System ===
Login as:
1. Admin
2. Visitor
3. Staff
4. Exit
Choose: 1

=== Admin Panel ===
1. Add Schedule
2. View All Schedules
3. Logout
Choose: 2
No schedules available.

Choose: 1
Enter date (e.g. 2025-06-15): 2026-05-13
Enter time slot (e.g. 10:00-12:00): 10:00-12:00
Enter number of tickets: 50
Schedule added: 2026-05-13 | 10:00-12:00 | Tickets: 50
```

```
Choose: 1
Enter date (e.g. 2025-06-15): 2026-05-13
Enter time slot (e.g. 10:00-12:00): 13:00-15:00
Enter number of tickets: 50
Schedule added: 2026-05-13 | 13:00-15:00 | Tickets: 50
```

```
Choose: 2
Date | Time Slot | Available Seats
2026-05-13 | 10:00-12:00 | 50
2026-05-13 | 13:00-15:00 | 50
```

---

### Visitor Operations

```
Login as: 2
Enter your name: Chihnitha
Enter your ID: 25121

1. View Schedule
2. Book Ticket
3. Logout
Choose: 1
Date | Time Slot | Available Seats
2026-05-13 | 10:00-12:00 | 50
2026-05-13 | 13:00-15:00 | 50
```

```
Choose: 2
Enter date: 2026-05-14
Enter time slot: 10:00-12:00
Number of tickets: 2
No schedule found for 2026-05-14 10:00-12:00
```

```
Choose: 2
Enter date: 2026-05-13
Enter time slot: 10:00-12:00
Number of tickets: 2
Booking successful! Your Ticket ID: 1000
```

---

### Staff Operations

```
Login as: 3

1. Validate Ticket
2. Logout
Choose: 1
Enter ticket ID: 1000
Valid Ticket: ID:1000 | Chihnitha | 2026-05-13 | 10:00-12:00 | Tickets:2
Entry Allowed.
```

---

## Tools / Technologies Used

- VS Code
- Java
- OOP Concepts (Encapsulation, Inheritance, Polymorphism, Abstraction)
- Scanner
- java.time.LocalDate
- UML Diagrams

---

## Conclusion

This system replaces manual ticket booking with an automated solution that manages schedules, seat availability, ticket issuing, and validation efficiently using OOP principles in Java.

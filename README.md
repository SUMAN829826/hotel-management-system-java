 Hotel Management System (Java OOP Project)

A console-based software application built using **Java Object-Oriented Programming (OOP)** principles to streamline hotel operations including room management, guest registration, room reservation, check-in/check-out, and automated billing.

 Team Members
 Ullas Nayaka (`1BG25AI106`)
 Suman Muchakhandi (1BG25AI098)


## Key Modules
* **Room Management (`Room.java`):** Manages room numbers, room types (Standard, Deluxe, Suite), pricing per night, and real-time availability status.
* **Guest Management (`Guest.java`):** Registers guest details including guest ID, full name, and contact information.
* **Reservation & Billing (`Reservation.java`):** Handles room bookings, tracks stay duration, updates room occupancy, and calculates final checkout bills.
* **System Controller (`HotelManager.java` & `Main.java`):** Coordinates available room listings, new bookings, check-outs, and the interactive reception menu.

## Project Structure
```text
hotel-management-system-java/
├── src/
│   ├── Main.java
│   ├── HotelManager.java
│   ├── Room.java
│   ├── Guest.java
│   └── Reservation.java
└── README.md

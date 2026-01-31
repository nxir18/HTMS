# Hotel Reservation System

# GINAGAWA PA LANG PO ITO

## Project Purpose

This is a Java-based Hotel Reservation System designed to manage hotel bookings and operations. The system provides separate interfaces for administrators and guests, allowing admins to manage rooms, customers, and transactions, while guests can make bookings and view their reservations. The system uses file-based storage for data persistence, storing information in text files for customers, rooms, bookings, and payments.

## Folder Structure

```
Hotel Reservation System Project - InfoManagement/
├── README.md                    # Project documentation
├── bin/                         # Compiled output files (generated)
│   ├── admin/
│   │   ├── model/
│   │   ├── service/
│   │   └── ui/
│   ├── common/
│   │   ├── filehandler/
│   │   └── model/
│   └── guest/
│       ├── model/
│       ├── service/
│       └── ui/
├── data/                        # Data storage directory
│   ├── master/                  # Master data files
│   │   ├── customers.txt       # Customer information
│   │   └── rooms.txt           # Room details
│   └── transactions/            # Transaction data
│       ├── bookings.txt        # Booking records
│       ├── payments.txt        # Payment records
│       └── TR0001.txt          # Individual transaction files
├── lib/                         # External dependencies (JAR files)
└── src/                         # Source code
    ├── Main.java               # Application entry point
    ├── admin/                  # Administrator module
    │   ├── model/
    │   │   └── Customer.java   # Admin customer model
    │   ├── service/
    │   │   └── AdminService.java # Admin business logic
    │   └── ui/
    │       └── AdminMenu.java  # Admin user interface
    ├── common/                 # Shared components
    │   ├── filehandler/
    │   │   └── TransactionFileHandler.java # File I/O operations
    │   └── model/              # Common data models
    │       ├── Booking.java    # Booking entity
    │       ├── Payment.java    # Payment entity
    │       └── Room.java       # Room entity
    └── guest/                  # Guest module
        ├── model/
        │   └── Customer.java   # Guest customer model
        ├── service/
        │   └── GuestBookingService.java # Guest booking logic
        └── ui/
            └── GuestMenu.java  # Guest user interface
```

## Technologies Used

- **Java**: Core programming language for the application
- **File I/O**: Text file-based data persistence for storing and retrieving information
- **Object-Oriented Design**: Modular architecture with separate packages for admin, guest, and common functionality
- **Console-based UI**: Text-based user interfaces for interaction

<!--
## Getting Started

1. Ensure Java is installed on your system
2. Compile the project: `javac -d bin src/**/*.java`
3. Run the application: `java -cp bin Main`
4. Follow the menu prompts for admin or guest operations
-->

## Features

- **Admin Functions**: Manage rooms, customers, and view transactions
- **Guest Functions**: Make bookings, view reservations, and manage payments
- **Data Persistence**: All data is stored in text files for simplicity
- **Modular Design**: Separate concerns for admin, guest, and common operations


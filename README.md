# Hotel Management System

A desktop-based **Hotel Management System** built using **Java**, **JavaFX**, and **Maven**. The application provides an intuitive graphical interface for managing hotel room bookings, monitoring occupancy, tracking booking history, and maintaining persistent hotel records using file serialization.

Designed as an object-oriented desktop application, this project demonstrates Java GUI development, file handling, modular programming, and data persistence.

---

## Features

- **Interactive Dashboard**
  - Displays total rooms
  - Shows occupied and available rooms
  - Displays total revenue
  - Provides a quick overview of hotel occupancy

- **Room Management**
  - View all hotel rooms
  - Track room availability
  - Monitor occupancy status

- **Booking Management**
  - Create new room bookings
  - Store guest information
  - Automatically update room availability

- **Booking History**
  - Maintain records of previous bookings
  - View reservation history

- **Persistent Storage**
  - Saves room information between sessions
  - Stores booking history using serialized files
  - Automatically loads existing data when the application starts

- **Modern JavaFX Interface**
  - Multi-tab user interface
  - Custom CSS styling
  - Custom fonts and images
  - Responsive desktop layout

---

## Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Core programming language |
| JavaFX | Desktop GUI development |
| Maven | Build and dependency management |
| Java Collections Framework | Data management |
| Java File I/O | Reading and writing application data |
| Object Serialization | Persistent storage of rooms and bookings |
| JavaFX CSS | User interface styling |
| VS Code | Development environment |

---

## Concepts Demonstrated

- Object-Oriented Programming (OOP)
- Encapsulation
- Modular Programming
- Event-Driven Programming
- JavaFX UI Development
- Java Collections Framework
- Object Serialization
- File Handling
- Exception Handling
- Maven Project Structure

---

## Project Architecture

The application follows a modular object-oriented architecture where each class has a dedicated responsibility.

```text
                 ┌──────────────────────────┐
                 │      JavaFX GUI          │
                 │      (MainApp.java)      │
                 └────────────┬─────────────┘
                              │
          ┌───────────────────┼───────────────────┐
          │                   │                   │
          ▼                   ▼                   ▼
     Dashboard           Room Management     Booking History
                              │
                              ▼
                  Observable Collections
                              │
               ┌──────────────┴──────────────┐
               ▼                             ▼
          Room.java                    Booking.java
               │                             │
               └──────────────┬──────────────┘
                              ▼
                     FileHandler.java
                              │
                ┌─────────────┴─────────────┐
                ▼                           ▼
            rooms.dat                  history.dat
```

### Components

**MainApp.java**
- Launches the JavaFX application
- Builds and manages the graphical interface
- Handles user interactions and application workflow

**Room.java**
- Represents hotel room information
- Maintains room availability and occupancy details

**Booking.java**
- Stores guest and reservation details

**FileHandler.java**
- Handles loading and saving application data
- Uses Java object serialization for persistent storage

---

## Project Structure

```
Hotel-Management-System/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── hotel/
│       │       ├── MainApp.java
│       │       ├── Room.java
│       │       ├── Booking.java
│       │       └── FileHandler.java
│       │
│       └── resources/
│           ├── images/
│           ├── fonts/
│           └── style.css
│
├── history.dat
├── rooms.dat
├── pom.xml
└── README.md
```

---

## Getting Started

### Prerequisites

Before running the project, ensure you have the following installed:

- Java Development Kit (JDK) 23.0.1
- Apache Maven 3.8 or later
- Internet connection (required only during the first build so Maven can download JavaFX 23.0.1 dependencies)


### Clone the Repository

```bash
git clone https://github.com/AnyutaK/hotel_mgmt_system.git
cd hotel_mgmt_system
```
### Run the Application

```bash
mvn clean javafx:run
```
Maven will automatically download the required JavaFX 23.0.1 dependencies during the first build.


## Future Enhancements

- Integrate a relational database (MySQL/Oracle)
- Implement secure user authentication
- Add role-based access (Admin/Receptionist)
- Advanced room search and filtering
- Billing and invoice generation
- Export booking reports to PDF or Excel
- Email confirmation for bookings
- Analytics dashboard with occupancy trends
- Online reservation management

## Author

**Anyuta Kumar**

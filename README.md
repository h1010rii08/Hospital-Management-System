# Hospital-Management-System
A console-based Hospital Management System developed using Java OOP concepts and Array List to manage patient registration, records, searching, updating, deleting, and billing.
# Hospital Management System

A console-based Hospital Management System developed using Java. This project uses Object-Oriented Programming (OOP) concepts and ArrayList to manage hospital patient records and billing operations.

## Features

- Register Outpatients
- Register Inpatients
- Display All Patients
- Search Patients by Patient ID
- Update Patient Information
- Delete Patient Records
- Calculate Patient Bills
- Prevent Duplicate Patient IDs

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Java Scanner

## OOP Concepts Implemented

- **Abstraction:** Abstract Patient class.
- **Inheritance:** Outpatient and Inpatient extend Patient.
- **Encapsulation:** Private attributes with getters and setters.
- **Polymorphism:** Method overriding for displaying details and calculating bills.

## Project Structure

```text
Hospital-Management-System/
│
├── src/
│   └── HospitalManagementSystem.java
│
├── README.md
└── .gitignore
```

## How to Run

1. Clone this repository:

```bash
git clone https://github.com/YOUR-USERNAME/Hospital-Management-System.git
```

2. Open the project in your Java IDE.

3. Compile the Java file:

```bash
javac src/HospitalManagementSystem.java
```

4. Run the application:

```bash
java -cp src HospitalManagementSystem
```

## Data Storage

This project uses ArrayList for temporary data storage. Patient records are stored in memory and are not permanently saved after the application closes.

## Future Improvements

- Doctor Management
- Appointment Management
- Room Management
- Payment Management
- Database Integration
- Graphical User Interface

## Author

Developed as a Java programming project to practice Object-Oriented Programming concepts and collection handling.

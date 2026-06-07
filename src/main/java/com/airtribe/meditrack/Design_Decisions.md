# Design Decisions

## Overview

MediTrack is designed as a modular, object-oriented hospital management system that follows SOLID principles and common design patterns.

## Architecture

The project is divided into multiple layers:

### Entity Layer

Contains business objects:

* Patient
* Doctor
* Appointment
* Bill

### Service Layer

Contains application logic:

* PatientService
* DoctorService
* AppointmentService
* PersistenceService

### Utility Layer

Contains helper classes:

* AIHelper
* DateUtil
* DataStore

### Exception Layer

Contains custom exception classes for validation and error handling.

## Design Patterns Used

### Factory Pattern

Bill generation is implemented using:

```java
BillFactory.createBill(...)
```

Benefits:

* Encapsulates bill creation logic.
* Improves maintainability.
* Supports future bill types.

### Observer Pattern

Appointment notifications are implemented using:

```java
ConsoleAppointmentObserver
```

Benefits:

* Loose coupling.
* Easy addition of notification channels.
* Better scalability.

## Data Persistence

The application supports:

* CSV Storage
* Snapshot Saving

Persistence logic is isolated in PersistenceService.

## Error Handling

Custom exceptions are used for:

* Invalid Patient IDs
* Invalid Doctor IDs
* Validation Failures

This improves readability and debugging.

## Scalability Considerations

Future enhancements may include:

* Database Integration
* REST APIs
* GUI/Web Interface
* Email/SMS Notifications
* Multi-user Authentication

## Conclusion

The project emphasizes clean code, maintainability, extensibility, and separation of concerns while demonstrating practical Java OOP concepts and design patterns.

# Parking Management System

A backend REST API for managing parking lots, vehicle entries/exits, and revenue tracking with secure JWT-based authentication.

---

## Table of Contents
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Sample LaTeX Equation](#sample-latex-equation)
- [License](#license)

---

## Features
- **User Authentication:** JWT-based login and registration
- **Role-based Authorization:** `ADMIN` and `OPERATOR` roles
- **Parking Slot Management:** Add, view, and track parking slots
- **Vehicle Entry & Exit:** Record vehicle parking with timestamps
- **Revenue Calculation:** Compute daily revenue for admins
- **Validation & Error Handling:** Request validation and global exception handling

---

## Technology Stack
- **Backend:** Java 17, Spring Boot 3
- **Database:** MySQL
- **Security:** Spring Security, JWT
- **Build Tool:** Maven
- **IDE Support:** VS Code, IntelliJ IDEA

---

## Getting Started

### Clone the repository:
```bash
git clone https://github.com/manas-janapati/parking-management-system-backend.git
cd parking-management-system-backend

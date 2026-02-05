# Parking Management System

A robust backend REST API for managing parking lots, vehicle entries/exits, and revenue tracking with secure authentication and role-based access control.

## Features

- **Secure Authentication** - JWT-based stateless authentication
- **Role-Based Access Control** - ADMIN and OPERATOR roles with specific permissions
- **Parking Slot Management** - Add, view, and manage parking slots
- **Vehicle Entry/Exit** - Track vehicle movements with timestamps
- **Revenue Tracking** - Daily revenue calculation and reporting
- **Slot Availability** - Real-time available slot information
- **Password Security** - BCrypt encryption for user credentials

## Technology Stack

- **Backend Framework:** Spring Boot 3
- **Language:** Java 17
- **Security:** Spring Security + JWT
- **Database:** MySQL
- **Build Tool:** Maven
- **Testing:** JUnit, Spring Boot Test

## Prerequisites

Before running this application, make sure you have:

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+
- Git

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/manas-janapati/parking-management-system-backend.git
   cd parking-management-system-backend
   ```

2. **Configure the database**
   
   Create a MySQL database:
   ```sql
   CREATE DATABASE parking_db;
   ```

   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/parking_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   The application will start on `http://localhost:8080`

5. **Create initial admin user**
   
   Insert an admin user directly into the database:
   ```sql
   INSERT INTO users (username, password, role)
   VALUES ('admin', '$2a$10$yourBCryptHashedPassword', 'ADMIN');
   ```

## API Documentation

### Authentication Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/auth/register` | Register new operator | Public |
| POST | `/auth/login` | Login and receive JWT | Public |

**Register Request:**
```json
{
  "username": "operator1",
  "password": "securepass123"
}
```

**Login Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Admin Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/admin/add-slot` | Add new parking slot | ADMIN only |
| GET | `/admin/revenue` | Get today's revenue | ADMIN only |

**Add Slot Request:**
```json
{
  "slotNumber": "A1",
  "slotType": "CAR"
}
```

**Revenue Response:**
```json
{
  "totalRevenue": 500.0,
  "date": "2026-02-05"
}
```

### Parking Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/parking/entry` | Record vehicle entry | ADMIN, OPERATOR |
| POST | `/parking/exit` | Record vehicle exit & calculate fee | ADMIN, OPERATOR |
| GET | `/parking/available-slots` | List available slots | ADMIN, OPERATOR |

**Vehicle Entry Request:**
```json
{
  "vehicleNumber": "KA01AB1234",
  "slotNumber": "A1"
}
```

**Vehicle Exit Response:**
```json
{
  "exitTime": "2026-02-05T14:30:00",
  "price": 50.0
}
```

### Authorization

All protected endpoints require a JWT token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

## 🗄️ Database Schema

### Users Table
- `id` (BIGINT, Primary Key)
- `username` (VARCHAR, Unique)
- `password` (VARCHAR, BCrypt hashed)
- `role` (ENUM: ADMIN, OPERATOR)

### ParkingSlot Table
- `id` (BIGINT, Primary Key)
- `slotNumber` (VARCHAR, Unique)
- `slotType` (ENUM: CAR, BIKE, etc.)
- `status` (ENUM: AVAILABLE, OCCUPIED)

### Vehicle Table
- `id` (BIGINT, Primary Key)
- `vehicleNumber` (VARCHAR)
- `slot_id` (BIGINT, Foreign Key)
- `entryTime` (DATETIME)
- `exitTime` (DATETIME)
- `price` (DOUBLE)

## Testing

Run tests using Maven:
```bash
mvn test
```

### Testing with Postman

1. Register a new user via `/auth/register`
2. Login via `/auth/login` to get JWT token
3. Add the token to Authorization header: `Bearer <token>`
4. Test all endpoints with appropriate roles

## Security Features

- **JWT Authentication** - Stateless token-based authentication
- **BCrypt Password Encryption** - Secure password storage
- **Role-Based Authorization** - Different permissions for ADMIN and OPERATOR
- **Protected Endpoints** - All sensitive operations require authentication

## Future Enhancements

- [ ] Support for multiple parking lot locations
- [ ] Dynamic pricing based on duration
- [ ] Admin dashboard with analytics and charts
- [ ] Vehicle type-specific pricing rates
- [ ] Email notifications for bookings
- [ ] Mobile application integration
- [ ] Payment gateway integration
- [ ] Parking reservation system

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author

**Manas Janapati**

- GitHub: [@manas-janapati](https://github.com/manas-janapati)

⭐ If you find this project helpful, please consider giving it a star!

# RentVideo – Online Video Rental System

## Project Overview

RentVideo is a RESTful API application developed using Spring Boot and MySQL. It allows users to register, authenticate using JWT, browse available videos, and rent or return videos. Administrators can manage the video collection.

## Technologies Used

- Java 18
- Spring Boot 4.2.1
- Spring Security
- JWT Authentication
- BCrypt Password Encoding
- Spring Data JPA
- MySQL 8
- Gradle
- Postman

## Features

### 1. User Management
- User registration with email, password, first name, last name and role.
- Passwords are securely hashed using BCrypt.
- Default role is CUSTOMER.
- JWT-based login authentication.
- Stateless authentication.

### 2. Role-Based Authorization

The application supports two roles:

| Role | Permissions |
|---|---|
| CUSTOMER | Browse available videos, rent videos and return rented videos |
| ADMIN | All customer permissions, plus create, update and delete videos |

### 3. Video Management
- Create new videos.
- Browse available videos.
- Retrieve video details by ID.
- Update video details.
- Delete videos.
- Videos are initially available for rent.

### 4. Rental Management
- Customers can rent available videos.
- A customer can have a maximum of two active rentals.
- A video cannot be rented while it is already unavailable.
- Customers can return videos they have rented.
- Rental history is maintained using rental and return timestamps.

## API Endpoints

### Authentication

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Register a user | Public |
| POST | `/api/auth/login` | Authenticate and generate JWT | Public |

### Video Management

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/videos` | Create a video | ADMIN |
| GET | `/api/videos` | Browse available videos | CUSTOMER, ADMIN |
| GET | `/api/videos/{id}` | Get video details | CUSTOMER, ADMIN |
| PUT | `/api/videos/{id}` | Update a video | ADMIN |
| DELETE | `/api/videos/{id}` | Delete a video | ADMIN |

### Rental Management

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/videos/{videoId}/rent` | Rent a video | CUSTOMER, ADMIN |
| POST | `/api/videos/{videoId}/return` | Return a rented video | CUSTOMER, ADMIN |

## Database Design

The application uses MySQL with three main entities:

- **User:** Stores user information, credentials and roles.
- **Video:** Stores video details and availability status.
- **Rental:** Stores rental information, user association, video association, rental date and return date.

The Rental entity maintains historical rental records. A rental is considered active when its return timestamp is null.

## Security Implementation

- Spring Security handles authentication and authorization.
- Passwords are stored using BCrypt hashing.
- JWT tokens are generated after successful login.
- JWT tokens are signed using HS256.
- The application uses stateless session management.
- Protected requests require a Bearer token.
- Role-based access restrictions protect administrative operations.

## Setup and Execution

### Prerequisites

- Java 18 or compatible configured JDK.
- MySQL 8.
- Git.
- Gradle wrapper (included in the repository).

### 1. Clone the repository

```bash
git clone https://github.com/prajwalkorade02/rentvideo.git
cd rentvideo
git checkout advanced-rentvideo
```

### 2. Create the MySQL database

```sql
CREATE DATABASE rentvideo_db;
```

### 3. Configure environment variables

Set the database password and JWT secret as environment variables.

PowerShell:

```powershell
$env:DB_PASSWORD = Read-Host "Enter MySQL password"
$env:JWT_SECRET = Read-Host "Enter JWT secret"
```

The JWT secret must be a Base64-encoded cryptographically secure key containing at least 32 random bytes.

### 4. Run the application

```powershell
./gradlew bootRun
```

The application runs at:

`http://localhost:8080`

### 5. Run tests

```powershell
./gradlew clean test
```

## Authentication Example

Register a user:

`POST /api/auth/register`

```json
{
  "email": "customer@example.com",
  "password": "password123",
  "firstName": "Test",
  "lastName": "Customer"
}
```

Login:

`POST /api/auth/login`

```json
{
  "email": "customer@example.com",
  "password": "password123"
}
```

Use the returned JWT token for protected APIs:

```http
Authorization: Bearer <JWT_TOKEN>
```

## Rental Business Rules

1. Only available videos can be rented.
2. A customer can have at most two active rentals.
3. An unavailable video cannot be rented again.
4. A customer can return only their own active rental.
5. Returning a video marks it available again.
6. Rental history is retained in the database.

## Error Handling

The application handles common errors using appropriate HTTP status codes, including:

- `400 Bad Request` – Invalid request or rental limit exceeded.
- `401 Unauthorized` – Missing or invalid authentication.
- `403 Forbidden` – Insufficient permissions.
- `404 Not Found` – User, video or active rental not found.
- `409 Conflict` – Duplicate registration or unavailable video, where applicable.

## Repository

GitHub: https://github.com/prajwalkorade02/rentvideo

Branch: `advanced-rentvideo`

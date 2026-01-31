# JWT Authentication Server

A Spring Boot application demonstrating JWT (JSON Web Token) based authentication and authorization.

## 🚀 Features

- **JWT Token Generation** - Secure token generation for authenticated users
- **Spring Security Integration** - Full integration with Spring Security
- **MySQL Database** - Persistent user storage with JPA/Hibernate
- **Protected Endpoints** - Demonstration of secured API routes

## 🛠️ Tech Stack

| Technology      | Version |
| --------------- | ------- |
| Java            | 17      |
| Spring Boot     | 3.5.10  |
| Spring Security | Latest  |
| MySQL           | 8.0     |
| JJWT            | 0.12.5  |

## 📁 Project Structure

```
src/main/java/com/jwt/
├── JwtauthenticationserverApplication.java  # Main application entry
├── config/
│   ├── MySecurityConfig.java               # Security configuration
│   └── JwtAuthenticationFilter.java        # JWT filter for requests
├── controller/
│   ├── JwtController.java                  # Token generation endpoint
│   └── Home.java                           # Protected endpoints
├── helper/
│   └── JwtUtil.java                        # JWT utility methods
├── model/
│   ├── User.java                           # User entity
│   ├── JwtRequest.java                     # Login request DTO
│   ├── JwtResponse.java                    # Token response DTO
│   └── CustomUserDetails.java              # UserDetails implementation
├── repo/
│   └── UserRepository.java                 # User JPA repository
└── service/
    └── CustomUserDetailsService.java       # User details service
```

## ⚙️ Setup & Installation

### Prerequisites

- Java 17 or higher
- MySQL 8.0
- Maven 3.6+

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/jwtauthentication.git
cd jwtauthentication
```

### 2. Create MySQL Database

```sql
CREATE DATABASE loginapp;
```

### 3. Configure Environment Variables

Copy the example environment file and update with your credentials:

```bash
cp .env.example .env
```

Edit `.env` with your database credentials:

```properties
DB_URL=jdbc:mysql://localhost:3306/loginapp
DB_USERNAME=root
DB_PASSWORD=your_password_here
```

### 4. Run the Application

**Option 1: Using Maven Wrapper**

```bash
# Set environment variables first
export DB_PASSWORD=your_password

./mvnw spring-boot:run
```

**Option 2: Using your IDE**

- Import as Maven project
- Set environment variables in run configuration
- Run `JwtauthenticationserverApplication.java`

The server will start at `http://localhost:8080`

## 🔑 API Endpoints

### Generate Token

```http
POST /token
Content-Type: application/json

{
    "username": "testuser",
    "password": "testpassword"
}
```

**Response:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### Access Protected Resource

```http
GET /welcome
Authorization: Bearer <your_jwt_token>
```

**Response:**

```
this is a private page this page is not unauthenticated users
```

## 🔒 Security Notes

- Never commit `.env` files containing real credentials
- The JWT secret key should be stored securely in production
- Tokens expire after 5 hours (configurable in `JwtUtil.java`)

## 📝 License

This project is for educational purposes.

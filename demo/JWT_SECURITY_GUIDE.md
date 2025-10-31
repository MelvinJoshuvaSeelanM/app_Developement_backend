# JWT Security Implementation Guide

## 🚀 How to Run
```bash
mvn spring-boot:run
```

## 🔐 Authentication Flow

### 1. Sign Up (Create Admin User)
```
POST /api/auth/signup
Content-Type: application/json

{
  "username": "admin",
  "email": "admin@example.com",
  "password": "admin123",
  "role": "ADMIN"
}
```

### 2. Sign In (Get JWT Token)
```
POST /api/auth/signin
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "username": "admin",
  "role": "ADMIN"
}
```

### 3. Use JWT Token in Swagger
1. Go to Swagger UI: http://localhost:8080/swagger-ui.html
2. Click "Authorize" button (🔒)
3. Enter: `Bearer YOUR_JWT_TOKEN`
4. Click "Authorize"

## 🛡️ Role-Based Access Control

### ADMIN Role
- ✅ Create users (`POST /api/users`)
- ✅ Get all users (`GET /api/users`)
- ✅ Update users (`PUT /api/users/{id}`)
- ✅ Delete users (`DELETE /api/users/{id}`)
- ✅ Access all other endpoints

### USER Role
- ✅ Get user by ID (`GET /api/users/{id}`)
- ✅ Access customers, bookings, facilities, etc.
- ❌ Cannot create/update/delete users

### Public Access
- ✅ Authentication endpoints (`/api/auth/**`)
- ✅ Swagger documentation
- ✅ H2 Console

## 📚 API Endpoints

### Authentication
- `POST /api/auth/signup` - Register new user
- `POST /api/auth/signin` - Login and get JWT token

### Users (ADMIN only for CRUD)
- `POST /api/users` - Create user (ADMIN)
- `GET /api/users` - Get all users (ADMIN)
- `GET /api/users/{id}` - Get user by ID (ADMIN/USER)
- `PUT /api/users/{id}` - Update user (ADMIN)
- `DELETE /api/users/{id}` - Delete user (ADMIN)

### Other Entities (Authenticated users)
- All CRUD operations for Customers, Bookings, Facilities, Payments, Notifications

## 🔧 Testing in Swagger

1. **Start Application**: `mvn spring-boot:run`
2. **Open Swagger**: http://localhost:8080/swagger-ui.html
3. **Create Admin User**: Use `/api/auth/signup` with role "ADMIN"
4. **Login**: Use `/api/auth/signin` to get JWT token
5. **Authorize**: Click 🔒 button and enter `Bearer YOUR_TOKEN`
6. **Test Endpoints**: All secured endpoints now accessible

## 💾 Database Access
- **H2 Console**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (empty)

## 🔒 Security Features
- ✅ JWT Token Authentication
- ✅ Role-based Authorization (ADMIN/USER)
- ✅ Password Encryption (BCrypt)
- ✅ Swagger Integration with JWT
- ✅ CORS Support
- ✅ Session Stateless
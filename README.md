# Direct Hotel Booking System

A comprehensive hotel reservation and package booking platform built with Spring Boot 3 and PostgreSQL 17.

## 🏗️ Technology Stack

- **Backend**: Spring Boot 3.2.2 (Java 21)
- **Database**: PostgreSQL 17
- **Security**: JWT (JSON Web Token)
- **API Documentation**: Swagger/OpenAPI 3
- **File Storage**: AWS S3
- **Containerization**: Docker & Docker Compose
- **Build Tool**: Maven

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.9+
- Docker & Docker Compose (for containerized deployment)
- PostgreSQL 17 (if running locally without Docker)
- AWS Account (for S3 image storage)

## 🚀 Quick Start

### Local Development (Without Docker)

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd direct-booking-java
   ```

2. **Configure the database**

   Create a PostgreSQL database:
   ```sql
   CREATE DATABASE hotel_booking_dev;
   ```

3. **Configure application properties**

   Update `src/main/resources/application-dev.yml` with your database credentials.

4. **Build the project**
   ```bash
   mvn clean install
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

6. **Access the application**
   - API Base URL: http://localhost:8080/api/v1
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - Health Check: http://localhost:8080/actuator/health

### Docker Deployment

1. **Create environment file**
   ```bash
   cp .env.template .env
   ```

2. **Edit `.env` file with your configuration**
   - Set secure database password
   - Configure JWT secret (256-bit base64 encoded)
   - Add AWS credentials and S3 bucket name

3. **Build and run with Docker Compose**
   ```bash
   docker-compose up -d
   ```

4. **View logs**
   ```bash
   docker-compose logs -f app
   ```

5. **Stop the application**
   ```bash
   docker-compose down
   ```

## 📚 API Documentation

Once the application is running, visit:
- **Development**: http://localhost:8080/swagger-ui.html
- **Production**: https://api.hotel-booking.com/swagger-ui.html

### Authentication

Most endpoints require JWT authentication. Include the token in the `Authorization` header:

```
Authorization: Bearer <your-jwt-token>
```

### Sample API Endpoints

#### Authentication
- `POST /api/v1/auth/register` - Register new user
- `POST /api/v1/auth/login` - Login and get JWT token
- `POST /api/v1/auth/refresh` - Refresh access token

#### Hotels
- `GET /api/v1/hotels` - Get all hotels (paginated)
- `GET /api/v1/hotels/{id}` - Get hotel details
- `GET /api/v1/hotels/search` - Search hotels by location and rating

#### Bookings
- `POST /api/v1/bookings` - Create a booking (requires authentication)
- `GET /api/v1/bookings/{id}` - Get booking details
- `DELETE /api/v1/bookings/{id}` - Cancel booking

## 🗄️ Database Schema

The application uses PostgreSQL 17 with the following key features:

- **Partitioned Tables**: Bookings table is partitioned by check-in date (monthly)
- **JSONB Support**: Hotel and room amenities stored as JSONB
- **Array Types**: Image URLs stored as PostgreSQL arrays
- **Triggers**: Auto-update hotel ratings when reviews are added

### Database Migrations

Flyway manages database migrations automatically on startup. Migration scripts are located in:
```
src/main/resources/db/migration/
```

## 🔒 Security

- **Password Encryption**: BCrypt with 12 rounds
- **JWT Authentication**: Access tokens (15 min) + Refresh tokens (7 days)
- **CORS Configuration**: Configurable per environment
- **Input Validation**: Bean Validation (JSR-380)

## 🧪 Testing

Run tests with:
```bash
mvn test
```

Run tests with coverage:
```bash
mvn clean verify
```

## 📦 Building for Production

1. **Build the application**
   ```bash
   mvn clean package -Pprod
   ```

2. **The JAR file will be created at**
   ```
   target/hotel-booking-1.0.0-SNAPSHOT.jar
   ```

3. **Run the JAR**
   ```bash
   java -jar target/hotel-booking-1.0.0-SNAPSHOT.jar
   ```

## 🔧 Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `SPRING_PROFILES_ACTIVE` | Active Spring profile | `dev` |
| `DB_HOST` | Database host | `localhost` |
| `DB_PORT` | Database port | `5432` |
| `DB_NAME` | Database name | `hotel_booking` |
| `DB_USERNAME` | Database username | `admin` |
| `DB_PASSWORD` | Database password | - |
| `JWT_SECRET` | JWT signing key (256-bit) | - |
| `JWT_ACCESS_EXPIRATION` | Access token expiration (ms) | `900000` |
| `JWT_REFRESH_EXPIRATION` | Refresh token expiration (ms) | `604800000` |
| `AWS_ACCESS_KEY_ID` | AWS access key | - |
| `AWS_SECRET_ACCESS_KEY` | AWS secret key | - |
| `S3_BUCKET_NAME` | S3 bucket name | - |
| `AWS_REGION` | AWS region | `us-east-1` |

## 📁 Project Structure

```
src/
├── main/
│   ├── java/io/directbooking/
│   │   ├── config/              # Configuration classes
│   │   ├── controller/          # REST controllers
│   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── request/         # API request DTOs
│   │   │   └── response/        # API response DTOs
│   │   ├── entity/              # JPA entities
│   │   │   ├── base/            # Base entity classes
│   │   │   └── enums/           # Enumerations
│   │   ├── exception/           # Custom exceptions
│   │   ├── repository/          # Data access layer
│   │   ├── security/            # Security components
│   │   └── service/             # Business logic
│   └── resources/
│       ├── db/migration/        # Flyway migration scripts
│       ├── application.yml      # Base configuration
│       ├── application-dev.yml  # Development config
│       └── application-prod.yml # Production config
└── test/                        # Test classes
```

## 🐛 Troubleshooting

### Database Connection Issues
- Verify PostgreSQL is running: `docker-compose ps`
- Check database credentials in application properties
- Ensure database exists: `psql -U admin -d hotel_booking`

### JWT Token Errors
- Verify JWT_SECRET is properly configured (256-bit minimum)
- Check token expiration settings
- Ensure system clock is synchronized

### Port Already in Use
```bash
# Find process using port 8080
lsof -i :8080

# Kill the process
kill -9 <PID>
```

## 📈 Monitoring

The application includes Spring Boot Actuator endpoints:

- `/actuator/health` - Health check
- `/actuator/info` - Application info
- `/actuator/metrics` - Application metrics
- `/actuator/prometheus` - Prometheus metrics (production only)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the Apache License 2.0 - see the LICENSE file for details.

## 📞 Support

For support and questions:
- Email: support@hotelbooking.com
- Documentation: See CLAUDE.md for detailed architecture and design decisions

## 🗺️ Roadmap

- [ ] Redis caching integration (Phase 2)
- [ ] Payment gateway integration
- [ ] Email notification system
- [ ] Admin dashboard
- [ ] Mobile app API optimization
- [ ] CI/CD pipeline setup
- [ ] Comprehensive test coverage
- [ ] Performance optimization
=======



# 호텔 예약 시스템 - 상세 아키텍처 구성

## 1. 시스템 개요

### 1.1 프로젝트 정의
- **명칭**: 호텔 예약 시스템 (Hotel Reservation System)
- **목적**: 호텔 객실 및 패키지 상품 통합 예약 플랫폼
- **아키텍처 패턴**: Monolithic Layered Architecture
- **개발 단계**: 2단계 (1단계: 핵심 기능, 2단계: 성능 최적화)

### 1.2 핵심 비즈니스 도메인
```
┌─────────────────────────────────────────┐
│         Hotel Booking System            │
├─────────────────────────────────────────┤
│ • 호텔/객실 관리                         │
│ • 패키지 상품 관리                       │
│ • 예약/결제 처리                         │
│ • 사용자 관리 및 인증                    │
│ • 리뷰/평가 시스템                       │
└─────────────────────────────────────────┘
```

---

## 2. 기술 스택 아키텍처

### 2.1 Technology Stack Map

```
┌──────────────────────────────────────────────────────┐
│                    Client Layer                       │
│  React 18 + Tailwind CSS + shadcn/ui                 │
│  (모바일/태블릿/데스크톱 반응형)                      │
└──────────────────────────────────────────────────────┘
                         ↓ HTTPS/REST
┌──────────────────────────────────────────────────────┐
│                 Application Layer                     │
│  Spring Boot 4 + Java SE 25                          │
│  • RESTful API                                       │
│  • JWT Authentication                                │
│  • Swagger/OpenAPI Docs                              │
└──────────────────────────────────────────────────────┘
                         ↓
┌──────────────────────────────────────────────────────┐
│                   Data Layer                          │
│  ┌────────────────┐  ┌─────────────┐  ┌───────────┐ │
│  │ PostgreSQL 18  │  │Redis (2단계)│  │  AWS S3   │ │
│  │ (Primary DB)   │  │  (Cache)    │  │ (Images)  │ │
│  └────────────────┘  └─────────────┘  └───────────┘ │
└──────────────────────────────────────────────────────┘
                         ↓
┌──────────────────────────────────────────────────────┐
│              Infrastructure Layer                     │
│  Docker + Docker Compose                             │
│  (향후: Kubernetes, CI/CD)                           │
└──────────────────────────────────────────────────────┘
```

### 2.2 Version Matrix

| Component | Version | Purpose |
|-----------|---------|---------|
| **Java** | SE 25 | 백엔드 언어 |
| **Spring Boot** | 4.x | 애플리케이션 프레임워크 |
| **PostgreSQL** | 18 | 관계형 데이터베이스 |
| **Redis** | 7.x (2단계) | 캐시 레이어 |
| **React** | 18.x | 프론트엔드 프레임워크 |
| **Node.js** | 20.x LTS | 프론트엔드 빌드 |
| **Docker** | 최신 | 컨테이너화 |

---

## 3. 레이어드 아키텍처 설계

### 3.1 Backend Layered Architecture

```
┌────────────────────────────────────────────────────┐
│              Presentation Layer                     │
│  ┌──────────────┐  ┌──────────────┐              │
│  │ Controllers  │  │  Exception   │              │
│  │  (REST API)  │  │   Handlers   │              │
│  └──────────────┘  └──────────────┘              │
│         ↓                  ↓                       │
└────────────────────────────────────────────────────┘
                    ↓
┌────────────────────────────────────────────────────┐
│               Business Layer                        │
│  ┌──────────────┐  ┌──────────────┐              │
│  │  Services    │←→│   DTOs       │              │
│  │  (Business   │  │ (Data        │              │
│  │   Logic)     │  │  Transfer)   │              │
│  └──────────────┘  └──────────────┘              │
│         ↓                                          │
└────────────────────────────────────────────────────┘
                    ↓
┌────────────────────────────────────────────────────┐
│              Persistence Layer                      │
│  ┌──────────────┐  ┌──────────────┐              │
│  │ Repositories │←→│   Entities   │              │
│  │   (JPA)      │  │   (Domain    │              │
│  │              │  │    Models)   │              │
│  └──────────────┘  └──────────────┘              │
│         ↓                                          │
└────────────────────────────────────────────────────┘
                    ↓
┌────────────────────────────────────────────────────┐
│              Infrastructure Layer                   │
│  • PostgreSQL (JPA/Hibernate)                      │
│  • AWS S3 (이미지 스토리지)                         │
│  • Redis (캐싱 - 2단계)                            │
│  • JWT Security                                    │
└────────────────────────────────────────────────────┘
```

### 3.2 패키지 구조

```
src/main/java/com/hotelbooking/
├── config/                    # 설정 클래스
│   ├── SecurityConfig.java
│   ├── JwtConfig.java
│   ├── SwaggerConfig.java
│   ├── S3Config.java
│   └── DatabaseConfig.java
├── controller/                # REST Controllers
│   ├── AuthController.java
│   ├── HotelController.java
│   ├── RoomController.java
│   ├── PackageController.java
│   ├── BookingController.java
│   ├── PaymentController.java
│   └── ReviewController.java
├── service/                   # 비즈니스 로직
│   ├── AuthService.java
│   ├── HotelService.java
│   ├── RoomService.java
│   ├── PackageService.java
│   ├── BookingService.java
│   ├── PaymentService.java
│   └── ReviewService.java
├── repository/                # 데이터 접근 계층
│   ├── UserRepository.java
│   ├── HotelRepository.java
│   ├── RoomRepository.java
│   ├── PackageRepository.java
│   ├── BookingRepository.java
│   └── ReviewRepository.java
├── entity/                    # JPA 엔티티
│   ├── User.java
│   ├── Hotel.java
│   ├── Room.java
│   ├── Package.java
│   ├── Booking.java
│   ├── Payment.java
│   └── Review.java
├── dto/                       # Data Transfer Objects
│   ├── request/
│   │   ├── LoginRequest.java
│   │   ├── BookingRequest.java
│   │   └── PaymentRequest.java
│   └── response/
│       ├── HotelResponse.java
│       ├── BookingResponse.java
│       └── ApiResponse.java
├── security/                  # 보안 관련
│   ├── JwtTokenProvider.java
│   ├── JwtAuthenticationFilter.java
│   └── CustomUserDetailsService.java
├── exception/                 # 예외 처리
│   ├── CustomException.java
│   ├── GlobalExceptionHandler.java
│   └── ErrorCode.java
└── util/                      # 유틸리티
    ├── DateUtil.java
    ├── ValidationUtil.java
    └── S3Util.java
```

---

## 4. 데이터베이스 아키텍처

### 4.1 PostgreSQL 18 선정 근거

| 기능 | 이점 | 비즈니스 임팩트 |
|------|------|----------------|
| **WAL 처리 2배 향상** | 높은 동시성 처리 | 동시 예약 요청 처리 성능 향상 |
| **Vacuum 메모리 20배 감소** | 백그라운드 작업 최소화 | 서비스 안정성 |
| **JSON_TABLE 지원** | JSONB 쿼리 강화 | 패키지 메타데이터 쿼리 효율 |
| **COPY 성능 2배** | 대량 데이터 처리 | 초기 데이터 마이그레이션, 통계 처리 |
| **파티션 MERGE/SPLIT** | 데이터 관리 용이성 | 예약 이력 데이터 관리 |

### 4.2 ERD (Entity Relationship Diagram)

```
┌─────────────┐         ┌──────────────┐         ┌─────────────┐
│    Users    │         │   Hotels     │         │    Rooms    │
├─────────────┤         ├──────────────┤         ├─────────────┤
│ id (PK)     │         │ id (PK)      │         │ id (PK)     │
│ email       │         │ name         │         │ hotel_id(FK)│
│ password    │         │ location     │    ┌────│ room_type   │
│ name        │         │ rating       │    │    │ price       │
│ role        │         │ images[]     │◄───┘    │ capacity    │
│ created_at  │         │ created_at   │         │ inventory   │
└──────┬──────┘         └──────┬───────┘         └──────┬──────┘
       │                       │                        │
       │                       │                        │
       │                       ├────────────────────────┤
       │                       │                        │
       │                ┌──────▼────────┐         ┌────▼────────┐
       │                │   Packages    │         │  Bookings   │
       │                ├───────────────┤         ├─────────────┤
       │                │ id (PK)       │         │ id (PK)     │
       │                │ name          │         │ user_id(FK) │
       │                │ type          │         │ room_id(FK) │
       │                │ room_id(FK)   │         │ package_id  │
       │                │ services[]    │◄────────┤ check_in    │
       │                │ price         │         │ check_out   │
       │                │ discount      │         │ status      │
       │                └───────────────┘         │ total_price │
       │                                          └──────┬──────┘
       │                                                 │
       │                                                 │
       ├────────────────┬────────────────────────────────┤
       │                │                                │
┌──────▼──────┐  ┌──────▼──────┐              ┌────────▼────────┐
│   Reviews   │  │  Payments   │              │  Notifications  │
├─────────────┤  ├─────────────┤              ├─────────────────┤
│ id (PK)     │  │ id (PK)     │              │ id (PK)         │
│ user_id(FK) │  │ booking_id  │              │ user_id(FK)     │
│ booking_id  │  │ amount      │              │ booking_id(FK)  │
│ rating      │  │ method      │              │ type            │
│ comment     │  │ status      │              │ sent_at         │
│ created_at  │  │ created_at  │              │ is_read         │
└─────────────┘  └─────────────┘              └─────────────────┘
```

### 4.3 주요 테이블 설계

#### Users Table
```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    role VARCHAR(20) DEFAULT 'USER', -- USER, ADMIN
    tier VARCHAR(20) DEFAULT 'BRONZE', -- BRONZE, SILVER, GOLD, PLATINUM
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role);
```

#### Hotels Table
```sql
CREATE TABLE hotels (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    location VARCHAR(500) NOT NULL,
    address VARCHAR(500),
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    rating DECIMAL(3, 2) DEFAULT 0.00,
    review_count INT DEFAULT 0,
    amenities JSONB, -- {wifi: true, parking: true, pool: true}
    images TEXT[], -- S3 URLs
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_hotels_location ON hotels(location);
CREATE INDEX idx_hotels_rating ON hotels(rating DESC);
```

#### Rooms Table
```sql
CREATE TABLE rooms (
    id BIGSERIAL PRIMARY KEY,
    hotel_id BIGINT REFERENCES hotels(id) ON DELETE CASCADE,
    room_type VARCHAR(50) NOT NULL, -- STANDARD, DELUXE, SUITE
    name VARCHAR(200) NOT NULL,
    description TEXT,
    base_price DECIMAL(10, 2) NOT NULL,
    capacity INT NOT NULL,
    bed_type VARCHAR(50), -- SINGLE, DOUBLE, QUEEN, KING
    area DECIMAL(6, 2), -- 평방미터
    amenities JSONB,
    images TEXT[],
    total_inventory INT NOT NULL, -- 총 객실 수
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_rooms_hotel_id ON rooms(hotel_id);
CREATE INDEX idx_rooms_type ON rooms(room_type);
```

#### Packages Table
```sql
CREATE TABLE packages (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    package_type VARCHAR(50) NOT NULL, -- ROMANCE, FAMILY, BUSINESS, WELLNESS, SEASONAL
    description TEXT,
    room_id BIGINT REFERENCES rooms(id),
    base_price DECIMAL(10, 2) NOT NULL,
    discount_rate DECIMAL(5, 2) DEFAULT 0.00,
    services JSONB, -- {breakfast: true, dinner: false, spa: true}
    activities JSONB, -- {golf: true, pool: true, fitness: true}
    partnerships JSONB, -- {rental_car: true, tour: true}
    sale_start_date DATE,
    sale_end_date DATE,
    is_active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_packages_type ON packages(package_type);
CREATE INDEX idx_packages_active ON packages(is_active);
```

#### Bookings Table (파티션 테이블)
```sql
CREATE TABLE bookings (
    id BIGSERIAL,
    user_id BIGINT REFERENCES users(id),
    room_id BIGINT REFERENCES rooms(id),
    package_id BIGINT REFERENCES packages(id),
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    guest_count INT NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING', -- PENDING, CONFIRMED, CANCELLED, COMPLETED
    total_price DECIMAL(10, 2) NOT NULL,
    special_requests TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id, check_in_date)
) PARTITION BY RANGE (check_in_date);

-- 파티션 생성 (월별)
CREATE TABLE bookings_2026_01 PARTITION OF bookings
    FOR VALUES FROM ('2026-01-01') TO ('2026-02-01');
CREATE TABLE bookings_2026_02 PARTITION OF bookings
    FOR VALUES FROM ('2026-02-01') TO ('2026-03-01');
-- ... (자동 파티션 생성 스크립트 별도 작성)

CREATE INDEX idx_bookings_user_id ON bookings(user_id);
CREATE INDEX idx_bookings_status ON bookings(status);
CREATE INDEX idx_bookings_dates ON bookings(check_in_date, check_out_date);
```

#### Payments Table
```sql
CREATE TABLE payments (
    id BIGSERIAL PRIMARY KEY,
    booking_id BIGINT REFERENCES bookings(id),
    amount DECIMAL(10, 2) NOT NULL,
    payment_method VARCHAR(50) NOT NULL, -- CARD, BANK_TRANSFER, PAYPAL
    status VARCHAR(20) DEFAULT 'PENDING', -- PENDING, COMPLETED, FAILED, REFUNDED
    transaction_id VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_payments_booking_id ON payments(booking_id);
CREATE INDEX idx_payments_status ON payments(status);
```

#### Reviews Table
```sql
CREATE TABLE reviews (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(id),
    booking_id BIGINT REFERENCES bookings(id),
    hotel_id BIGINT REFERENCES hotels(id),
    package_id BIGINT REFERENCES packages(id),
    rating INT CHECK (rating >= 1 AND rating <= 5),
    comment TEXT,
    images TEXT[],
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_reviews_hotel_id ON reviews(hotel_id);
CREATE INDEX idx_reviews_package_id ON reviews(package_id);
CREATE INDEX idx_reviews_rating ON reviews(rating DESC);
```

---

## 5. API 아키텍처

### 5.1 RESTful API 설계 원칙

```
✓ 명사 기반 리소스 URL
✓ HTTP Method 활용 (GET, POST, PUT, DELETE)
✓ 계층적 URL 구조
✓ 쿼리 파라미터로 필터링/정렬
✓ 응답 코드 표준화
✓ API 버저닝 (/api/v1)
```

### 5.2 API Response 표준 포맷

```json
{
  "success": true,
  "message": "요청이 성공했습니다",
  "data": {
    // 실제 데이터
  },
  "pagination": {
    "page": 1,
    "size": 20,
    "totalPages": 5,
    "totalElements": 100
  },
  "timestamp": "2026-02-12T10:30:00Z"
}
```

### 5.3 Error Response 표준 포맷

```json
{
  "success": false,
  "error": {
    "code": "BOOKING_NOT_AVAILABLE",
    "message": "선택하신 날짜에 예약 가능한 객실이 없습니다",
    "details": [
      {
        "field": "check_in_date",
        "message": "이미 예약된 날짜입니다"
      }
    ]
  },
  "timestamp": "2026-02-12T10:30:00Z"
}
```

### 5.4 주요 API 플로우

#### 예약 프로세스 (Booking Flow)
```
1. 검색 → GET /api/v1/rooms/search
   ↓
2. 가용성 확인 → POST /api/v1/bookings/check-availability
   ↓
3. 예약 생성 → POST /api/v1/bookings
   ↓
4. 결제 처리 → POST /api/v1/payments
   ↓
5. 예약 확정 → PUT /api/v1/bookings/:id (status: CONFIRMED)
   ↓
6. 알림 발송 (자동)
```

---

## 6. 보안 아키텍처

### 6.1 JWT 인증 플로우

```
┌─────────┐                 ┌──────────────┐                 ┌──────────┐
│ Client  │                 │  API Server  │                 │    DB    │
└────┬────┘                 └──────┬───────┘                 └─────┬────┘
     │                             │                               │
     │ 1. POST /auth/login         │                               │
     ├────────────────────────────>│                               │
     │   {email, password}         │ 2. Validate Credentials       │
     │                             ├──────────────────────────────>│
     │                             │<──────────────────────────────┤
     │                             │ 3. Generate JWT               │
     │                             │   - Access Token (15min)      │
     │                             │   - Refresh Token (7days)     │
     │ 4. Return Tokens            │                               │
     │<────────────────────────────┤                               │
     │                             │                               │
     │ 5. API Request              │                               │
     │    Authorization: Bearer    │                               │
     ├────────────────────────────>│                               │
     │                             │ 6. Validate JWT               │
     │                             │ 7. Process Request            │
     │<────────────────────────────┤                               │
     │                             │                               │
     │ 8. Token Refresh            │                               │
     │ POST /auth/refresh          │                               │
     ├────────────────────────────>│                               │
     │<────────────────────────────┤                               │
```

### 6.2 Security Layers

| Layer | 구현 사항 |
|-------|----------|
| **Transport** | HTTPS Only, TLS 1.3 |
| **Authentication** | JWT (Access + Refresh Token) |
| **Authorization** | Role-Based Access Control (USER, ADMIN) |
| **Input Validation** | Bean Validation, XSS Prevention |
| **SQL Injection** | JPA Parameterized Queries |
| **CORS** | Whitelist 기반 허용 |
| **Rate Limiting** | (2단계) Redis 기반 API Rate Limit |

### 6.3 JWT Token 구조

```json
// Access Token (15분)
{
  "sub": "user@example.com",
  "userId": 12345,
  "role": "USER",
  "tier": "GOLD",
  "iat": 1676201234,
  "exp": 1676202134
}

// Refresh Token (7일)
{
  "sub": "user@example.com",
  "userId": 12345,
  "tokenType": "refresh",
  "iat": 1676201234,
  "exp": 1676806034
}
```

---

## 7. 배포 아키텍처

### 7.1 Docker Compose 구성

```yaml
version: '3.8'

services:
  # Backend Application
  app:
    build: ./backend
    ports:
      - "8080:8080"
    environment:
      - SPRING_PROFILES_ACTIVE=prod
      - DB_HOST=postgres
      - REDIS_HOST=redis
    depends_on:
      - postgres
      - redis

  # PostgreSQL 18
  postgres:
    image: postgres:18-alpine
    environment:
      POSTGRES_DB: hotel_booking
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: ${DB_PASSWORD}
    volumes:
      - postgres_data:/var/lib/postgresql/data
      - ./init.sql:/docker-entrypoint-initdb.d/init.sql
    ports:
      - "5432:5432"

  # Redis (2단계)
  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"
    volumes:
      - redis_data:/data

  # Frontend (React)
  frontend:
    build: ./frontend
    ports:
      - "3000:80"
    depends_on:
      - app

volumes:
  postgres_data:
  redis_data:
```

### 7.2 환경별 배포 전략

| 환경 | 목적 | 특징 |
|------|------|------|
| **Local** | 개발 환경 | Docker Compose, Hot Reload |
| **Dev** | 통합 테스트 | 공유 개발 서버 |
| **Staging** | QA/UAT | Production 동일 구성 |
| **Production** | 실서비스 | HA 구성, 모니터링 |

---

## 8. 확장성 및 성능 고려사항

### 8.1 동시성 제어 (Concurrency Control)

```java
// 예약 중복 방지 - Pessimistic Lock
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT r FROM Room r WHERE r.id = :roomId")
Room findByIdWithLock(@Param("roomId") Long roomId);

// 재고 감소 트랜잭션
@Transactional(isolation = Isolation.SERIALIZABLE)
public Booking createBooking(BookingRequest request) {
    // 1. Lock 획득
    Room room = roomRepository.findByIdWithLock(request.getRoomId());

    // 2. 가용성 검증
    if (!isAvailable(room, request.getCheckIn(), request.getCheckOut())) {
        throw new BookingNotAvailableException();
    }

    // 3. 예약 생성
    Booking booking = new Booking(/* ... */);
    return bookingRepository.save(booking);
}
```

### 8.2 캐싱 전략 (2단계)

| 캐시 대상 | TTL | 전략 |
|----------|-----|------|
| **호텔 목록** | 1시간 | Cache-Aside |
| **객실 정보** | 30분 | Cache-Aside |
| **검색 결과** | 5분 | Write-Through |
| **사용자 세션** | 15분 | Session Store |
| **가용성 조회** | 1분 | Cache-Aside + Invalidation |

### 8.3 데이터베이스 최적화

```sql
-- 1. 인덱스 전략
CREATE INDEX idx_bookings_dates ON bookings(check_in_date, check_out_date);
CREATE INDEX idx_bookings_status ON bookings(status) WHERE status IN ('PENDING', 'CONFIRMED');

-- 2. 파티셔닝 (월별)
CREATE TABLE bookings PARTITION BY RANGE (check_in_date);

-- 3. 통계 정보 자동 갱신
ALTER TABLE bookings SET (autovacuum_analyze_scale_factor = 0.05);

-- 4. Connection Pool 설정
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
```

### 8.4 성능 목표

| 지표 | 목표 | 측정 방법 |
|------|------|----------|
| **API 응답 시간** | P95 < 500ms | Spring Actuator, Prometheus |
| **검색 쿼리** | < 200ms | PostgreSQL EXPLAIN ANALYZE |
| **예약 처리** | < 1초 | 트랜잭션 로그 |
| **동시 사용자** | 1,000명 | 부하 테스트 (JMeter) |
| **DB Connection** | Pool 사용률 < 80% | HikariCP Metrics |

---

## 9. 모니터링 및 운영

### 9.1 Observability Stack (2단계)

```
┌──────────────┐
│ Application  │
└──────┬───────┘
       │ Metrics, Logs, Traces
       ↓
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│ Prometheus   │────>│   Grafana    │     │     ELK      │
│  (Metrics)   │     │ (Dashboard)  │     │    Stack     │
└──────────────┘     └──────────────┘     │   (Logs)     │
                                           └──────────────┘
```

### 9.2 Health Check Endpoints

```
GET /health                    # 서버 상태
GET /actuator/health           # Spring Actuator
GET /actuator/metrics          # Prometheus Metrics
GET /actuator/info             # 애플리케이션 정보
```

---

## 10. 마이그레이션 및 확장 로드맵

### Phase 1 (현재 - 3개월)
- ✅ PostgreSQL 18 + Spring Boot 4 핵심 구현
- ✅ JWT 인증 시스템
- ✅ 호텔/객실/패키지/예약 기능
- ✅ AWS S3 이미지 업로드
- ✅ Docker 배포

### Phase 2 (4-6개월)
- 🔄 Redis 캐싱 도입
- 🔄 API Rate Limiting
- 🔄 성능 최적화 (쿼리, 인덱스)
- 🔄 모니터링 시스템 (Prometheus, Grafana)
- 🔄 CI/CD 파이프라인 구축

### Phase 3 (7-12개월)
- 📅 Kubernetes 배포
- 📅 마이크로서비스 전환 고려
- 📅 Event-Driven Architecture (Kafka)
- 📅 서비스 메시 (Istio)
- 📅 글로벌 확장 (CDN, Multi-Region)

---

이 상세 아키텍처 구성을 기반으로 각 모듈별 구현을 진행하시면 됩니다. 특정 섹션에 대해 더 상세한 설명이 필요하시면 말씀해주세요!

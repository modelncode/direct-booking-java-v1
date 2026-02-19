# 호텔 예약 시스템 (Hotel Reservation System)

## 프로젝트 개요
호텔 객실 예약 및 패키지 상품 구매를 지원하는 통합 예약 플랫폼

## 아키텍처 결정 사항 (Architecture Decision)

### 확정된 기술 스택
| 카테고리 | 기술 | 비고 |
|---------|------|------|
| **Frontend** | React.js + Tailwind CSS + shadcn/ui | 반응형 웹 |
| **Backend** | Spring Boot 4 | RESTful API |
| **Database** | PostgreSQL 18 | 관계형 DB, 성능 최적화 |
| **Cache** | Redis | 2단계 도입 예정 |
| **Storage** | AWS S3 | 이미지 저장 |
| **Auth** | JWT | Access + Refresh Token |
| **API Docs** | Swagger/OpenAPI | 자동 문서화 |
| **Deploy** | Docker + Docker Compose | 컨테이너 기반 배포 |

### 개발 단계
- **1단계**: PostgreSQL 18 + Spring Boot 4 + JWT + S3 + Docker 기반 핵심 기능 구현
- **2단계**: Redis 캐싱 도입, 성능 최적화, CI/CD 구축

### 설계 원칙
1. **모놀리식 아키텍처**: 초기 개발 속도 및 유지보수 용이성 우선
2. **레이어드 아키텍처**: Controller → Service → Repository 계층 분리
3. **확장 가능성**: 향후 마이크로서비스 전환 고려한 모듈화
4. **보안 우선**: JWT 인증, HTTPS, 입력 검증, SQL Injection 방지

## 시스템 아키텍처

### Frontend
- **프레임워크**: React.js 18+
- **스타일링**: Tailwind CSS
- **UI 컴포넌트**: shadcn/ui
- **반응형 디자인**: 모바일/태블릿/데스크톱 지원

### Backend
- **언어**: Java SE 25
- **프레임워크**: Spring Boot 4
- **API 방식**: RESTful API
- **API 문서화**: Swagger/OpenAPI

### 데이터 레이어
- **데이터베이스**: PostgreSQL 18 (관계형 데이터, 트랜잭션 무결성)
  - WAL 처리 성능 2배 향상: 높은 동시성 환경 최적화
  - Vacuum 메모리 20배 감소: 백그라운드 작업 영향 최소화
  - JSON_TABLE 지원: JSONB 데이터 쿼리 강화
  - COPY 성능 2배 향상: 대량 데이터 처리 개선
  - Failover 슬롯: 논리 복제 안정성 향상
  - 파티션 MERGE/SPLIT: 예약 데이터 관리 용이
- **캐싱**: Redis (2단계 이후 도입 예정 - 검색 결과, 세션 관리)

### 인프라
- **파일 스토리지**: AWS S3 (호텔/객실 이미지 저장)
- **인증/인가**: JWT (JSON Web Token) 기반 인증 시스템
- **컨테이너화**: Docker
- **배포 환경**: Docker 기반 배포

### 향후 확장 고려사항 (2단계 이후)
- **메시지 큐**: RabbitMQ / Kafka (알림, 비동기 작업)
- **API Gateway**: Kong / Traefik
- **서비스 메시 고려**: Istio (마이크로서비스 전환 시)

## 핵심 기능 요구사항

### 1. 사용자 관리
- 회원 가입/로그인/로그아웃
- 사용자 프로필 관리
- 예약 이력 조회
- 회원 등급 시스템

### 2. 호텔 및 객실 관리
- 호텔 정보 CRUD
- 객실 타입 관리 (스탠다드, 디럭스, 스위트)
- 객실 상세 정보 (가격, 인원, 침대 타입, 면적)
- 재고 관리
- 이미지 관리

### 3. 패키지 상품 관리
- 패키지 상품 CRUD
- 패키지 구성 요소
  - 객실 포함
  - 부가 서비스 (조식, 석식, 스파)
  - 액티비티 (골프, 수영장, 피트니스)
  - 제휴 서비스 (렌터카, 투어)
- 패키지 타입
  - 로맨스 패키지
  - 가족 패키지
  - 비즈니스 패키지
  - 웰니스 패키지
  - 시즌 패키지
- 패키지 가격 정책 및 할인
- 판매 기간 관리

### 4. 검색 및 조회
- 날짜/지역/인원수 기반 검색
- 패키지 상품 검색
- 필터링 및 정렬 (가격, 평점, 거리)
- 실시간 가용성 확인

### 5. 예약 관리
- 객실 예약
- 패키지 예약
- 예약 조회/수정/취소
- 중복 예약 방지 (동시성 제어)
- 예약 상태 관리
- 예약 확인 알림

### 6. 결제 시스템
- 다양한 결제 수단
- 결제 처리 및 검증
- 환불 처리
- 결제 내역 관리

### 7. 가격 정책
- 기본 요금 설정
- 시즌별/요일별 차등 요금
- 프로모션 및 쿠폰
- 조기 예약 할인
- 패키지 번들 할인

### 8. 리뷰 및 평가
- 투숙 후 리뷰 작성
- 패키지 상품 평가
- 평점 시스템
- 리뷰 조회 및 필터링

### 9. 관리자 기능
- 대시보드 (예약 현황, 매출 통계)
- 호텔/객실 관리
- 패키지 상품 관리
- 예약 모니터링
- 사용자 관리
- 정산 및 리포트

### 10. 알림 시스템
- 예약 확정/취소 알림
- 체크인 리마인더
- 패키지 서비스 이용 안내
- 프로모션 안내

## API 엔드포인트 설계

### Swagger 문서
```
개발 환경: http://localhost:8080/swagger/index.html
프로덕션: https://api.hotel-booking.com/swagger/index.html
```

### 인증 (Auth)
```
POST   /api/v1/auth/register       # 회원가입
POST   /api/v1/auth/login          # 로그인
POST   /api/v1/auth/logout         # 로그아웃
POST   /api/v1/auth/refresh        # 토큰 갱신
GET    /api/v1/auth/me             # 현재 사용자 정보
```

### 사용자 (Users)
```
GET    /api/v1/users/me            # 내 정보 조회
PUT    /api/v1/users/me            # 내 정보 수정
GET    /api/v1/users/me/bookings   # 내 예약 이력
DELETE /api/v1/users/me            # 회원 탈퇴
```

### 호텔 (Hotels)
```
GET    /api/v1/hotels              # 호텔 목록 조회
GET    /api/v1/hotels/:id          # 호텔 상세 조회
POST   /api/v1/hotels              # 호텔 등록 (관리자)
PUT    /api/v1/hotels/:id          # 호텔 수정 (관리자)
DELETE /api/v1/hotels/:id          # 호텔 삭제 (관리자)
GET    /api/v1/hotels/search       # 호텔 검색
```

### 객실 (Rooms)
```
GET    /api/v1/hotels/:hotelId/rooms           # 객실 목록
GET    /api/v1/hotels/:hotelId/rooms/:id       # 객실 상세
POST   /api/v1/hotels/:hotelId/rooms           # 객실 등록 (관리자)
PUT    /api/v1/hotels/:hotelId/rooms/:id       # 객실 수정 (관리자)
DELETE /api/v1/hotels/:hotelId/rooms/:id       # 객실 삭제 (관리자)
GET    /api/v1/rooms/search                    # 객실 검색
GET    /api/v1/rooms/:id/availability          # 객실 가용성 조회
```

### 패키지 (Packages)
```
GET    /api/v1/packages            # 패키지 목록
GET    /api/v1/packages/:id        # 패키지 상세
POST   /api/v1/packages            # 패키지 등록 (관리자)
PUT    /api/v1/packages/:id        # 패키지 수정 (관리자)
DELETE /api/v1/packages/:id        # 패키지 삭제 (관리자)
GET    /api/v1/packages/search     # 패키지 검색
```

### 예약 (Bookings)
```
POST   /api/v1/bookings                        # 예약 생성
GET    /api/v1/bookings/:id                    # 예약 상세
PUT    /api/v1/bookings/:id                    # 예약 수정
DELETE /api/v1/bookings/:id                    # 예약 취소
POST   /api/v1/bookings/check-availability     # 가용성 확인
GET    /api/v1/bookings/:id/details            # 예약 상세 정보 (서비스 포함)
```

### 결제 (Payments)
```
POST   /api/v1/payments            # 결제 처리
GET    /api/v1/payments/:id        # 결제 조회
POST   /api/v1/payments/:id/refund # 환불 처리
GET    /api/v1/payments/history    # 결제 내역
```

### 리뷰 (Reviews)
```
GET    /api/v1/hotels/:hotelId/reviews         # 호텔 리뷰 목록
GET    /api/v1/packages/:packageId/reviews     # 패키지 리뷰 목록
POST   /api/v1/bookings/:bookingId/reviews     # 리뷰 작성
PUT    /api/v1/reviews/:id                     # 리뷰 수정
DELETE /api/v1/reviews/:id                     # 리뷰 삭제
```

### 파일 업로드 (Upload)
```
POST   /api/v1/upload/image        # 이미지 업로드 (S3)
POST   /api/v1/upload/images       # 다중 이미지 업로드
DELETE /api/v1/upload/:key          # 이미지 삭제
GET    /api/v1/upload/:key/url     # Presigned URL 생성
```

### 관리자 (Admin)
```
GET    /api/v1/admin/dashboard             # 대시보드 데이터
GET    /api/v1/admin/bookings              # 전체 예약 관리
GET    /api/v1/admin/statistics            # 통계 데이터
GET    /api/v1/admin/statistics/revenue    # 매출 통계
GET    /api/v1/admin/users                 # 사용자 관리
PUT    /api/v1/admin/users/:id/role        # 사용자 권한 변경
```

### 헬스 체크
```
GET    /health                     # 서버 상태 확인
GET    /api/v1/health              # API 헬스 체크
```

package io.directbooking.exception;

import org.springframework.http.HttpStatus;


public enum ErrorCode {

    // Authentication & Authorization (1000-1999)
    INVALID_CREDENTIALS(1001, "Invalid email or password", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED_ACCESS(1002, "Unauthorized access", HttpStatus.UNAUTHORIZED),
    TOKEN_EXPIRED(1003, "Token has expired", HttpStatus.UNAUTHORIZED),
    INVALID_TOKEN(1004, "Invalid token", HttpStatus.UNAUTHORIZED),
    REFRESH_TOKEN_EXPIRED(1005, "Refresh token has expired", HttpStatus.UNAUTHORIZED),
    INSUFFICIENT_PERMISSIONS(1006, "Insufficient permissions", HttpStatus.FORBIDDEN),

    // User Related (2000-2999)
    USER_NOT_FOUND(2001, "User not found", HttpStatus.NOT_FOUND),
    USER_ALREADY_EXISTS(2002, "User with this email already exists", HttpStatus.CONFLICT),
    INVALID_USER_INPUT(2003, "Invalid user input", HttpStatus.BAD_REQUEST),

    // Hotel Related (3000-3999)
    HOTEL_NOT_FOUND(3001, "Hotel not found", HttpStatus.NOT_FOUND),
    HOTEL_ALREADY_EXISTS(3002, "Hotel already exists", HttpStatus.CONFLICT),
    INVALID_HOTEL_DATA(3003, "Invalid hotel data", HttpStatus.BAD_REQUEST),

    // Room Related (4000-4999)
    ROOM_NOT_FOUND(4001, "Room not found", HttpStatus.NOT_FOUND),
    ROOM_NOT_AVAILABLE(4002, "Room is not available for selected dates", HttpStatus.CONFLICT),
    INSUFFICIENT_INVENTORY(4003, "Insufficient room inventory", HttpStatus.CONFLICT),
    INVALID_ROOM_DATA(4004, "Invalid room data", HttpStatus.BAD_REQUEST),

    // Package Related (5000-5999)
    PACKAGE_NOT_FOUND(5001, "Package not found", HttpStatus.NOT_FOUND),
    PACKAGE_NOT_ACTIVE(5002, "Package is not currently active", HttpStatus.CONFLICT),
    PACKAGE_SOLD_OUT(5003, "Package is sold out", HttpStatus.CONFLICT),
    INVALID_PACKAGE_DATA(5004, "Invalid package data", HttpStatus.BAD_REQUEST),

    // Booking Related (6000-6999)
    BOOKING_NOT_FOUND(6001, "Booking not found", HttpStatus.NOT_FOUND),
    BOOKING_ALREADY_CANCELLED(6002, "Booking is already cancelled", HttpStatus.CONFLICT),
    BOOKING_CANNOT_BE_MODIFIED(6003, "Booking cannot be modified", HttpStatus.CONFLICT),
    INVALID_BOOKING_DATES(6004, "Invalid booking dates", HttpStatus.BAD_REQUEST),
    BOOKING_ALREADY_EXISTS(6005, "A booking already exists for these dates", HttpStatus.CONFLICT),
    PAST_DATE_BOOKING(6006, "Cannot book dates in the past", HttpStatus.BAD_REQUEST),

    // Payment Related (7000-7999)
    PAYMENT_NOT_FOUND(7001, "Payment not found", HttpStatus.NOT_FOUND),
    PAYMENT_FAILED(7002, "Payment processing failed", HttpStatus.PAYMENT_REQUIRED),
    PAYMENT_ALREADY_PROCESSED(7003, "Payment has already been processed", HttpStatus.CONFLICT),
    REFUND_FAILED(7004, "Refund processing failed", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_PAYMENT_AMOUNT(7005, "Invalid payment amount", HttpStatus.BAD_REQUEST),

    // Review Related (8000-8999)
    REVIEW_NOT_FOUND(8001, "Review not found", HttpStatus.NOT_FOUND),
    REVIEW_ALREADY_EXISTS(8002, "Review already exists for this booking", HttpStatus.CONFLICT),
    CANNOT_REVIEW_BEFORE_CHECKOUT(8003, "Cannot review before checkout", HttpStatus.CONFLICT),
    INVALID_RATING(8004, "Invalid rating value", HttpStatus.BAD_REQUEST),

    // File Upload Related (9000-9999)
    FILE_UPLOAD_FAILED(9001, "File upload failed", HttpStatus.INTERNAL_SERVER_ERROR),
    FILE_TOO_LARGE(9002, "File size exceeds maximum limit", HttpStatus.BAD_REQUEST),
    INVALID_FILE_TYPE(9003, "Invalid file type", HttpStatus.BAD_REQUEST),
    FILE_NOT_FOUND(9004, "File not found", HttpStatus.NOT_FOUND),

    // General Errors (10000+)
    INTERNAL_SERVER_ERROR(10001, "Internal server error occurred", HttpStatus.INTERNAL_SERVER_ERROR),
    VALIDATION_ERROR(10002, "Validation error", HttpStatus.BAD_REQUEST),
    RESOURCE_NOT_FOUND(10003, "Resource not found", HttpStatus.NOT_FOUND),
    BAD_REQUEST(10004, "Bad request", HttpStatus.BAD_REQUEST),
    DATABASE_ERROR(10005, "Database operation failed", HttpStatus.INTERNAL_SERVER_ERROR),
    EXTERNAL_SERVICE_ERROR(10006, "External service error", HttpStatus.SERVICE_UNAVAILABLE);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}

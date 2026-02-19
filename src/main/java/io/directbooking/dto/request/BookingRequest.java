package io.directbooking.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class BookingRequest {

    private Long roomId;

    private Long packageId;

    @NotNull(message = "Check-in date is required")
    @Future(message = "Check-in date must be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate checkInDate;

    @NotNull(message = "Check-out date is required")
    @Future(message = "Check-out date must be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate checkOutDate;

    @NotNull(message = "Guest count is required")
    @Min(value = 1, message = "Guest count must be at least 1")
    @Max(value = 10, message = "Guest count cannot exceed 10")
    private Integer guestCount;

    @Size(max = 500, message = "Special requests cannot exceed 500 characters")
    private String specialRequests;

    public BookingRequest() {
    }

    public BookingRequest(Long roomId, Long packageId, LocalDate checkInDate,
                          LocalDate checkOutDate, Integer guestCount, String specialRequests) {
        this.roomId = roomId;
        this.packageId = packageId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.guestCount = guestCount;
        this.specialRequests = specialRequests;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public Long getPackageId() {
        return packageId;
    }

    public void setPackageId(Long packageId) {
        this.packageId = packageId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Integer getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(Integer guestCount) {
        this.guestCount = guestCount;
    }

    public String getSpecialRequests() {
        return specialRequests;
    }

    public void setSpecialRequests(String specialRequests) {
        this.specialRequests = specialRequests;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long roomId;
        private Long packageId;
        private LocalDate checkInDate;
        private LocalDate checkOutDate;
        private Integer guestCount;
        private String specialRequests;

        public Builder roomId(Long roomId) {
            this.roomId = roomId;
            return this;
        }

        public Builder packageId(Long packageId) {
            this.packageId = packageId;
            return this;
        }

        public Builder checkInDate(LocalDate checkInDate) {
            this.checkInDate = checkInDate;
            return this;
        }

        public Builder checkOutDate(LocalDate checkOutDate) {
            this.checkOutDate = checkOutDate;
            return this;
        }

        public Builder guestCount(Integer guestCount) {
            this.guestCount = guestCount;
            return this;
        }

        public Builder specialRequests(String specialRequests) {
            this.specialRequests = specialRequests;
            return this;
        }

        public BookingRequest build() {
            return new BookingRequest(roomId, packageId, checkInDate, checkOutDate,
                                    guestCount, specialRequests);
        }
    }
}

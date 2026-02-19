package io.directbooking.service;

import io.directbooking.dto.request.BookingRequest;
import io.directbooking.dto.response.BookingResponse;
import io.directbooking.entity.Booking;
import io.directbooking.entity.Package;
import io.directbooking.entity.Room;
import io.directbooking.entity.User;
import io.directbooking.entity.enums.BookingStatus;
import io.directbooking.exception.CustomException;
import io.directbooking.exception.ErrorCode;
import io.directbooking.repository.BookingRepository;
import io.directbooking.repository.PackageRepository;
import io.directbooking.repository.RoomRepository;
import io.directbooking.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final PackageRepository packageRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository,
                          RoomRepository roomRepository, PackageRepository packageRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.packageRepository = packageRepository;
    }

    @Transactional
    public BookingResponse createBooking(Long userId, BookingRequest request) {
        // Validate dates
        if (request.getCheckInDate().isBefore(LocalDate.now())) {
            throw new CustomException(ErrorCode.PAST_DATE_BOOKING);
        }

        if (request.getCheckOutDate().isBefore(request.getCheckInDate())) {
            throw new CustomException(ErrorCode.INVALID_BOOKING_DATES);
        }

        // Validate user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        Booking booking = Booking.builder()
                .user(user)
                .checkInDate(request.getCheckInDate())
                .checkOutDate(request.getCheckOutDate())
                .guestCount(request.getGuestCount())
                .specialRequests(request.getSpecialRequests())
                .status(BookingStatus.PENDING)
                .build();

        // Handle room or package booking
        if (request.getRoomId() != null) {
            Room room = roomRepository.findById(request.getRoomId())
                    .orElseThrow(() -> new CustomException(ErrorCode.ROOM_NOT_FOUND));

            // Check availability
            Long overlappingBookings = bookingRepository.countOverlappingBookings(
                    request.getRoomId(),
                    request.getCheckInDate(),
                    request.getCheckOutDate()
            );

            if (overlappingBookings >= room.getTotalInventory()) {
                throw new CustomException(ErrorCode.ROOM_NOT_AVAILABLE);
            }

            booking.setRoom(room);
            booking.setTotalPrice(calculateRoomPrice(room, request.getCheckInDate(), request.getCheckOutDate()));

        } else if (request.getPackageId() != null) {
            Package packageEntity = packageRepository.findById(request.getPackageId())
                    .orElseThrow(() -> new CustomException(ErrorCode.PACKAGE_NOT_FOUND));

            if (!packageEntity.getIsActive()) {
                throw new CustomException(ErrorCode.PACKAGE_NOT_ACTIVE);
            }

            booking.setPackageEntity(packageEntity);
            booking.setTotalPrice(calculatePackagePrice(packageEntity, request.getCheckInDate(), request.getCheckOutDate()));

        } else {
            throw new CustomException(ErrorCode.BAD_REQUEST, "Either roomId or packageId must be provided");
        }

        Booking savedBooking = bookingRepository.save(booking);
        return convertToResponse(savedBooking);
    }

    @Transactional(readOnly = true)
    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new CustomException(ErrorCode.BOOKING_NOT_FOUND));
        return convertToResponse(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new CustomException(ErrorCode.BOOKING_NOT_FOUND));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new CustomException(ErrorCode.BOOKING_ALREADY_CANCELLED);
        }

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    private BigDecimal calculateRoomPrice(Room room, LocalDate checkIn, LocalDate checkOut) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        return room.getBasePrice().multiply(BigDecimal.valueOf(nights));
    }

    private BigDecimal calculatePackagePrice(Package packageEntity, LocalDate checkIn, LocalDate checkOut) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        BigDecimal baseTotal = packageEntity.getBasePrice().multiply(BigDecimal.valueOf(nights));

        if (packageEntity.getDiscountPercentage() != null && packageEntity.getDiscountPercentage().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal discount = baseTotal.multiply(packageEntity.getDiscountPercentage()).divide(BigDecimal.valueOf(100));
            return baseTotal.subtract(discount);
        }

        return baseTotal;
    }

    private BookingResponse convertToResponse(Booking booking) {
        return BookingResponse.builder()
                .id(booking.getId())
                .userId(booking.getUser().getId())
                .roomId(booking.getRoom() != null ? booking.getRoom().getId() : null)
                .packageId(booking.getPackageEntity() != null ? booking.getPackageEntity().getId() : null)
                .checkInDate(booking.getCheckInDate())
                .checkOutDate(booking.getCheckOutDate())
                .guestCount(booking.getGuestCount())
                .totalPrice(booking.getTotalPrice())
                .status(booking.getStatus().name())
                .specialRequests(booking.getSpecialRequests())
                .createdAt(booking.getCreatedAt())
                .updatedAt(booking.getUpdatedAt())
                .build();
    }
}

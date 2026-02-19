package io.directbooking.repository;

import io.directbooking.entity.Booking;
import io.directbooking.entity.enums.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    Page<Booking> findByUserId(Long userId, Pageable pageable);

    List<Booking> findByStatus(BookingStatus status);

    Page<Booking> findByStatus(BookingStatus status, Pageable pageable);

    @Query("SELECT b FROM Booking b WHERE b.user.id = :userId " +
           "AND b.status = :status")
    List<Booking> findByUserIdAndStatus(
            @Param("userId") Long userId,
            @Param("status") BookingStatus status
    );

    @Query("SELECT b FROM Booking b WHERE " +
           "b.checkInDate >= :startDate AND b.checkInDate <= :endDate")
    List<Booking> findBookingsInDateRange(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("SELECT COUNT(b) FROM Booking b WHERE " +
           "b.room.id = :roomId " +
           "AND b.status NOT IN ('CANCELLED', 'COMPLETED') " +
           "AND b.checkInDate < :checkOut " +
           "AND b.checkOutDate > :checkIn")
    Long countOverlappingBookings(
            @Param("roomId") Long roomId,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOut") LocalDate checkOut
    );

    @Query("SELECT b FROM Booking b WHERE " +
           "b.checkInDate = :tomorrow " +
           "AND b.status = 'CONFIRMED'")
    List<Booking> findBookingsCheckingInTomorrow(@Param("tomorrow") LocalDate tomorrow);
}

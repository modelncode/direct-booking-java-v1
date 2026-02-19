package io.directbooking.repository;

import io.directbooking.entity.Room;
import io.directbooking.entity.enums.RoomType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelId(Long hotelId);

    Page<Room> findByHotelId(Long hotelId, Pageable pageable);

    List<Room> findByRoomType(RoomType roomType);

    @Query("SELECT r FROM Room r WHERE " +
           "(:hotelId IS NULL OR r.hotel.id = :hotelId) " +
           "AND (:roomType IS NULL OR r.roomType = :roomType) " +
           "AND (:minPrice IS NULL OR r.basePrice >= :minPrice) " +
           "AND (:maxPrice IS NULL OR r.basePrice <= :maxPrice) " +
           "AND (:capacity IS NULL OR r.capacity >= :capacity)")
    Page<Room> searchRooms(
            @Param("hotelId") Long hotelId,
            @Param("roomType") RoomType roomType,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("capacity") Integer capacity,
            Pageable pageable
    );

    @Query("SELECT r FROM Room r WHERE r.id = :roomId " +
           "AND NOT EXISTS (" +
           "    SELECT b FROM Booking b " +
           "    WHERE b.room.id = r.id " +
           "    AND b.status NOT IN ('CANCELLED', 'COMPLETED') " +
           "    AND b.checkInDate < :checkOut " +
           "    AND b.checkOutDate > :checkIn" +
           ")")
    List<Room> findAvailableRooms(
            @Param("roomId") Long roomId,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOut") LocalDate checkOut
    );
}

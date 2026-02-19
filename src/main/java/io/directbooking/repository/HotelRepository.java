package io.directbooking.repository;

import io.directbooking.entity.Hotel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    Page<Hotel> findByLocationContainingIgnoreCase(String location, Pageable pageable);

    @Query("SELECT h FROM Hotel h WHERE " +
           "(:location IS NULL OR LOWER(h.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "AND (:minRating IS NULL OR h.rating >= :minRating)")
    Page<Hotel> searchHotels(
            @Param("location") String location,
            @Param("minRating") BigDecimal minRating,
            Pageable pageable
    );

    Page<Hotel> findByRatingGreaterThanEqual(BigDecimal minRating, Pageable pageable);
}

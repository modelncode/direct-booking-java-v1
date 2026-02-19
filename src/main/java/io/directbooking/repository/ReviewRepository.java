package io.directbooking.repository;

import io.directbooking.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByHotelId(Long hotelId);

    Page<Review> findByHotelId(Long hotelId, Pageable pageable);

    List<Review> findByPackageEntityId(Long packageId);

    Page<Review> findByPackageEntityId(Long packageId, Pageable pageable);

    Optional<Review> findByBookingId(Long bookingId);

    boolean existsByBookingId(Long bookingId);

    @Query("SELECT r FROM Review r WHERE r.hotel.id = :hotelId " +
           "AND (:minRating IS NULL OR r.rating >= :minRating)")
    Page<Review> findByHotelIdAndMinRating(
            @Param("hotelId") Long hotelId,
            @Param("minRating") Integer minRating,
            Pageable pageable
    );

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.hotel.id = :hotelId")
    Double calculateAverageRatingByHotelId(@Param("hotelId") Long hotelId);
}

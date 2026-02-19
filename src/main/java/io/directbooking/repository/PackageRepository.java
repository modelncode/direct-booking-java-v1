package io.directbooking.repository;

import io.directbooking.entity.Package;
import io.directbooking.entity.enums.PackageType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PackageRepository extends JpaRepository<Package, Long> {

    List<Package> findByHotelId(Long hotelId);

    Page<Package> findByHotelId(Long hotelId, Pageable pageable);

    List<Package> findByPackageTypeAndIsActive(PackageType packageType, Boolean isActive);

    @Query("SELECT p FROM Package p WHERE p.isActive = true " +
           "AND p.validFrom <= :date AND p.validUntil >= :date")
    List<Package> findActivePackagesForDate(@Param("date") LocalDate date);

    @Query("SELECT p FROM Package p WHERE " +
           "(:hotelId IS NULL OR p.hotel.id = :hotelId) " +
           "AND (:packageType IS NULL OR p.packageType = :packageType) " +
           "AND (:isActive IS NULL OR p.isActive = :isActive) " +
           "AND (:validDate IS NULL OR (p.validFrom <= :validDate AND p.validUntil >= :validDate))")
    Page<Package> searchPackages(
            @Param("hotelId") Long hotelId,
            @Param("packageType") PackageType packageType,
            @Param("isActive") Boolean isActive,
            @Param("validDate") LocalDate validDate,
            Pageable pageable
    );
}

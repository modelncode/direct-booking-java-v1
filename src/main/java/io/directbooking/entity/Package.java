package io.directbooking.entity;

import io.directbooking.entity.base.BaseEntity;
import io.directbooking.entity.enums.PackageType;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "packages")
public class Package extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @Enumerated(EnumType.STRING)
    @Column(name = "package_type", nullable = false, length = 50)
    private PackageType packageType;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "base_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal basePrice;

    @Column(name = "discount_percentage", precision = 5, scale = 2)
    private BigDecimal discountPercentage = BigDecimal.ZERO;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> services = new HashMap<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> activities = new HashMap<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> partnerships = new HashMap<>();

    @Column(name = "min_nights", nullable = false)
    private Integer minNights = 1;

    @Column(name = "max_nights")
    private Integer maxNights;

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_until", nullable = false)
    private LocalDate validUntil;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(columnDefinition = "text[]")
    private List<String> images = new ArrayList<>();

    public Package() {
    }

    public Package(Hotel hotel, PackageType packageType, String name, String description,
                   BigDecimal basePrice, BigDecimal discountPercentage, Map<String, Object> services,
                   Map<String, Object> activities, Map<String, Object> partnerships, Integer minNights,
                   Integer maxNights, LocalDate validFrom, LocalDate validUntil, Boolean isActive,
                   List<String> images) {
        this.hotel = hotel;
        this.packageType = packageType;
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.discountPercentage = discountPercentage;
        this.services = services;
        this.activities = activities;
        this.partnerships = partnerships;
        this.minNights = minNights;
        this.maxNights = maxNights;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.isActive = isActive;
        this.images = images;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public PackageType getPackageType() {
        return packageType;
    }

    public void setPackageType(PackageType packageType) {
        this.packageType = packageType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public BigDecimal getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(BigDecimal discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public Map<String, Object> getServices() {
        return services;
    }

    public void setServices(Map<String, Object> services) {
        this.services = services;
    }

    public Map<String, Object> getActivities() {
        return activities;
    }

    public void setActivities(Map<String, Object> activities) {
        this.activities = activities;
    }

    public Map<String, Object> getPartnerships() {
        return partnerships;
    }

    public void setPartnerships(Map<String, Object> partnerships) {
        this.partnerships = partnerships;
    }

    public Integer getMinNights() {
        return minNights;
    }

    public void setMinNights(Integer minNights) {
        this.minNights = minNights;
    }

    public Integer getMaxNights() {
        return maxNights;
    }

    public void setMaxNights(Integer maxNights) {
        this.maxNights = maxNights;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDate validUntil) {
        this.validUntil = validUntil;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Hotel hotel;
        private PackageType packageType;
        private String name;
        private String description;
        private BigDecimal basePrice;
        private BigDecimal discountPercentage = BigDecimal.ZERO;
        private Map<String, Object> services = new HashMap<>();
        private Map<String, Object> activities = new HashMap<>();
        private Map<String, Object> partnerships = new HashMap<>();
        private Integer minNights = 1;
        private Integer maxNights;
        private LocalDate validFrom;
        private LocalDate validUntil;
        private Boolean isActive = true;
        private List<String> images = new ArrayList<>();

        public Builder hotel(Hotel hotel) {
            this.hotel = hotel;
            return this;
        }

        public Builder packageType(PackageType packageType) {
            this.packageType = packageType;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder basePrice(BigDecimal basePrice) {
            this.basePrice = basePrice;
            return this;
        }

        public Builder discountPercentage(BigDecimal discountPercentage) {
            this.discountPercentage = discountPercentage;
            return this;
        }

        public Builder services(Map<String, Object> services) {
            this.services = services;
            return this;
        }

        public Builder activities(Map<String, Object> activities) {
            this.activities = activities;
            return this;
        }

        public Builder partnerships(Map<String, Object> partnerships) {
            this.partnerships = partnerships;
            return this;
        }

        public Builder minNights(Integer minNights) {
            this.minNights = minNights;
            return this;
        }

        public Builder maxNights(Integer maxNights) {
            this.maxNights = maxNights;
            return this;
        }

        public Builder validFrom(LocalDate validFrom) {
            this.validFrom = validFrom;
            return this;
        }

        public Builder validUntil(LocalDate validUntil) {
            this.validUntil = validUntil;
            return this;
        }

        public Builder isActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }

        public Builder images(List<String> images) {
            this.images = images;
            return this;
        }

        public Package build() {
            return new Package(hotel, packageType, name, description, basePrice, discountPercentage,
                             services, activities, partnerships, minNights, maxNights, validFrom,
                             validUntil, isActive, images);
        }
    }
}

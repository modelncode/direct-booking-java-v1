package io.directbooking.entity;

import io.directbooking.entity.base.BaseEntity;
import io.directbooking.entity.enums.RoomType;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "rooms")
public class Room extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false, length = 50)
    private RoomType roomType;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "base_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal basePrice;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "bed_type", length = 50)
    private String bedType;

    @Column(precision = 6, scale = 2)
    private BigDecimal area;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> amenities = new HashMap<>();

    @Column(columnDefinition = "text[]")
    private List<String> images = new ArrayList<>();

    @Column(name = "total_inventory", nullable = false)
    private Integer totalInventory;

    public Room() {
    }

    public Room(Hotel hotel, RoomType roomType, String name, String description,
                BigDecimal basePrice, Integer capacity, String bedType, BigDecimal area,
                Map<String, Object> amenities, List<String> images, Integer totalInventory) {
        this.hotel = hotel;
        this.roomType = roomType;
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.capacity = capacity;
        this.bedType = bedType;
        this.area = area;
        this.amenities = amenities;
        this.images = images;
        this.totalInventory = totalInventory;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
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

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public Map<String, Object> getAmenities() {
        return amenities;
    }

    public void setAmenities(Map<String, Object> amenities) {
        this.amenities = amenities;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public Integer getTotalInventory() {
        return totalInventory;
    }

    public void setTotalInventory(Integer totalInventory) {
        this.totalInventory = totalInventory;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Hotel hotel;
        private RoomType roomType;
        private String name;
        private String description;
        private BigDecimal basePrice;
        private Integer capacity;
        private String bedType;
        private BigDecimal area;
        private Map<String, Object> amenities = new HashMap<>();
        private List<String> images = new ArrayList<>();
        private Integer totalInventory;

        public Builder hotel(Hotel hotel) {
            this.hotel = hotel;
            return this;
        }

        public Builder roomType(RoomType roomType) {
            this.roomType = roomType;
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

        public Builder capacity(Integer capacity) {
            this.capacity = capacity;
            return this;
        }

        public Builder bedType(String bedType) {
            this.bedType = bedType;
            return this;
        }

        public Builder area(BigDecimal area) {
            this.area = area;
            return this;
        }

        public Builder amenities(Map<String, Object> amenities) {
            this.amenities = amenities;
            return this;
        }

        public Builder images(List<String> images) {
            this.images = images;
            return this;
        }

        public Builder totalInventory(Integer totalInventory) {
            this.totalInventory = totalInventory;
            return this;
        }

        public Room build() {
            return new Room(hotel, roomType, name, description, basePrice, capacity,
                          bedType, area, amenities, images, totalInventory);
        }
    }
}

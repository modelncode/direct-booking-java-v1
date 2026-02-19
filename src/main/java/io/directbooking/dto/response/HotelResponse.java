package io.directbooking.dto.response;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class HotelResponse {

    private Long id;
    private String name;
    private String description;
    private String location;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal rating;
    private Integer reviewCount;
    private Map<String, Object> amenities;
    private List<String> images;

    public HotelResponse() {
    }

    public HotelResponse(Long id, String name, String description, String location, String address,
                         BigDecimal latitude, BigDecimal longitude, BigDecimal rating,
                         Integer reviewCount, Map<String, Object> amenities, List<String> images) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.location = location;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.amenities = amenities;
        this.images = images;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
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

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String name;
        private String description;
        private String location;
        private String address;
        private BigDecimal latitude;
        private BigDecimal longitude;
        private BigDecimal rating;
        private Integer reviewCount;
        private Map<String, Object> amenities;
        private List<String> images;

        public Builder id(Long id) {
            this.id = id;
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

        public Builder location(String location) {
            this.location = location;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder latitude(BigDecimal latitude) {
            this.latitude = latitude;
            return this;
        }

        public Builder longitude(BigDecimal longitude) {
            this.longitude = longitude;
            return this;
        }

        public Builder rating(BigDecimal rating) {
            this.rating = rating;
            return this;
        }

        public Builder reviewCount(Integer reviewCount) {
            this.reviewCount = reviewCount;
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

        public HotelResponse build() {
            return new HotelResponse(id, name, description, location, address,
                                   latitude, longitude, rating, reviewCount, amenities, images);
        }
    }
}

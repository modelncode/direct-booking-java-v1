-- Create hotels table
CREATE TABLE hotels (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    location VARCHAR(500) NOT NULL,
    address VARCHAR(500),
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    rating DECIMAL(3, 2) DEFAULT 0.00,
    review_count INT DEFAULT 0,
    amenities JSONB DEFAULT '{}'::jsonb,
    images TEXT[] DEFAULT ARRAY[]::TEXT[],
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_rating CHECK (rating >= 0 AND rating <= 5),
    CONSTRAINT chk_review_count CHECK (review_count >= 0)
);

-- Create indexes
CREATE INDEX idx_hotels_location ON hotels(location);
CREATE INDEX idx_hotels_rating ON hotels(rating DESC);
CREATE INDEX idx_hotels_amenities ON hotels USING GIN (amenities);
CREATE INDEX idx_hotels_name ON hotels(name);

-- Add comments
COMMENT ON TABLE hotels IS 'Hotel properties in the booking system';
COMMENT ON COLUMN hotels.amenities IS 'JSONB field containing hotel amenities and features';
COMMENT ON COLUMN hotels.images IS 'Array of S3 image URLs';
COMMENT ON COLUMN hotels.rating IS 'Average rating from 0.00 to 5.00';

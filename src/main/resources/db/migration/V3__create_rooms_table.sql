-- Create rooms table
CREATE TABLE rooms (
    id BIGSERIAL PRIMARY KEY,
    hotel_id BIGINT NOT NULL REFERENCES hotels(id) ON DELETE CASCADE,
    room_type VARCHAR(50) NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    base_price DECIMAL(10, 2) NOT NULL,
    capacity INT NOT NULL,
    bed_type VARCHAR(50),
    area DECIMAL(6, 2),
    amenities JSONB DEFAULT '{}'::jsonb,
    images TEXT[] DEFAULT ARRAY[]::TEXT[],
    total_inventory INT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_room_type CHECK (room_type IN ('STANDARD', 'DELUXE', 'SUITE')),
    CONSTRAINT chk_base_price CHECK (base_price > 0),
    CONSTRAINT chk_capacity CHECK (capacity > 0),
    CONSTRAINT chk_total_inventory CHECK (total_inventory > 0)
);

-- Create indexes
CREATE INDEX idx_rooms_hotel_id ON rooms(hotel_id);
CREATE INDEX idx_rooms_type ON rooms(room_type);
CREATE INDEX idx_rooms_base_price ON rooms(base_price);
CREATE INDEX idx_rooms_capacity ON rooms(capacity);
CREATE INDEX idx_rooms_amenities ON rooms USING GIN (amenities);

-- Add comments
COMMENT ON TABLE rooms IS 'Hotel room inventory and details';
COMMENT ON COLUMN rooms.room_type IS 'Room category: STANDARD, DELUXE, SUITE';
COMMENT ON COLUMN rooms.base_price IS 'Base price per night in USD';
COMMENT ON COLUMN rooms.total_inventory IS 'Total number of rooms available';
COMMENT ON COLUMN rooms.amenities IS 'JSONB field containing room-specific amenities';

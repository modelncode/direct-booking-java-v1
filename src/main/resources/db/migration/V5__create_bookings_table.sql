-- Create bookings table with partitioning by check_in_date
CREATE TABLE bookings (
    id BIGSERIAL,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    room_id BIGINT REFERENCES rooms(id) ON DELETE SET NULL,
    package_id BIGINT REFERENCES packages(id) ON DELETE SET NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    guest_count INT NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    special_requests TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_booking_status CHECK (status IN ('PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED')),
    CONSTRAINT chk_guest_count CHECK (guest_count > 0),
    CONSTRAINT chk_total_price CHECK (total_price > 0),
    CONSTRAINT chk_booking_dates CHECK (check_out_date > check_in_date),
    CONSTRAINT chk_room_or_package CHECK (room_id IS NOT NULL OR package_id IS NOT NULL),
    PRIMARY KEY (id, check_in_date)
) PARTITION BY RANGE (check_in_date);

-- Create partitions for 2026-2028 (monthly partitions)
-- 2026 partitions
CREATE TABLE bookings_2026_01 PARTITION OF bookings FOR VALUES FROM ('2026-01-01') TO ('2026-02-01');
CREATE TABLE bookings_2026_02 PARTITION OF bookings FOR VALUES FROM ('2026-02-01') TO ('2026-03-01');
CREATE TABLE bookings_2026_03 PARTITION OF bookings FOR VALUES FROM ('2026-03-01') TO ('2026-04-01');
CREATE TABLE bookings_2026_04 PARTITION OF bookings FOR VALUES FROM ('2026-04-01') TO ('2026-05-01');
CREATE TABLE bookings_2026_05 PARTITION OF bookings FOR VALUES FROM ('2026-05-01') TO ('2026-06-01');
CREATE TABLE bookings_2026_06 PARTITION OF bookings FOR VALUES FROM ('2026-06-01') TO ('2026-07-01');
CREATE TABLE bookings_2026_07 PARTITION OF bookings FOR VALUES FROM ('2026-07-01') TO ('2026-08-01');
CREATE TABLE bookings_2026_08 PARTITION OF bookings FOR VALUES FROM ('2026-08-01') TO ('2026-09-01');
CREATE TABLE bookings_2026_09 PARTITION OF bookings FOR VALUES FROM ('2026-09-01') TO ('2026-10-01');
CREATE TABLE bookings_2026_10 PARTITION OF bookings FOR VALUES FROM ('2026-10-01') TO ('2026-11-01');
CREATE TABLE bookings_2026_11 PARTITION OF bookings FOR VALUES FROM ('2026-11-01') TO ('2026-12-01');
CREATE TABLE bookings_2026_12 PARTITION OF bookings FOR VALUES FROM ('2026-12-01') TO ('2027-01-01');

-- 2027 partitions
CREATE TABLE bookings_2027_01 PARTITION OF bookings FOR VALUES FROM ('2027-01-01') TO ('2027-02-01');
CREATE TABLE bookings_2027_02 PARTITION OF bookings FOR VALUES FROM ('2027-02-01') TO ('2027-03-01');
CREATE TABLE bookings_2027_03 PARTITION OF bookings FOR VALUES FROM ('2027-03-01') TO ('2027-04-01');
CREATE TABLE bookings_2027_04 PARTITION OF bookings FOR VALUES FROM ('2027-04-01') TO ('2027-05-01');
CREATE TABLE bookings_2027_05 PARTITION OF bookings FOR VALUES FROM ('2027-05-01') TO ('2027-06-01');
CREATE TABLE bookings_2027_06 PARTITION OF bookings FOR VALUES FROM ('2027-06-01') TO ('2027-07-01');
CREATE TABLE bookings_2027_07 PARTITION OF bookings FOR VALUES FROM ('2027-07-01') TO ('2027-08-01');
CREATE TABLE bookings_2027_08 PARTITION OF bookings FOR VALUES FROM ('2027-08-01') TO ('2027-09-01');
CREATE TABLE bookings_2027_09 PARTITION OF bookings FOR VALUES FROM ('2027-09-01') TO ('2027-10-01');
CREATE TABLE bookings_2027_10 PARTITION OF bookings FOR VALUES FROM ('2027-10-01') TO ('2027-11-01');
CREATE TABLE bookings_2027_11 PARTITION OF bookings FOR VALUES FROM ('2027-11-01') TO ('2027-12-01');
CREATE TABLE bookings_2027_12 PARTITION OF bookings FOR VALUES FROM ('2027-12-01') TO ('2028-01-01');

-- 2028 partitions
CREATE TABLE bookings_2028_01 PARTITION OF bookings FOR VALUES FROM ('2028-01-01') TO ('2028-02-01');
CREATE TABLE bookings_2028_02 PARTITION OF bookings FOR VALUES FROM ('2028-02-01') TO ('2028-03-01');
CREATE TABLE bookings_2028_03 PARTITION OF bookings FOR VALUES FROM ('2028-03-01') TO ('2028-04-01');
CREATE TABLE bookings_2028_04 PARTITION OF bookings FOR VALUES FROM ('2028-04-01') TO ('2028-05-01');
CREATE TABLE bookings_2028_05 PARTITION OF bookings FOR VALUES FROM ('2028-05-01') TO ('2028-06-01');
CREATE TABLE bookings_2028_06 PARTITION OF bookings FOR VALUES FROM ('2028-06-01') TO ('2028-07-01');
CREATE TABLE bookings_2028_07 PARTITION OF bookings FOR VALUES FROM ('2028-07-01') TO ('2028-08-01');
CREATE TABLE bookings_2028_08 PARTITION OF bookings FOR VALUES FROM ('2028-08-01') TO ('2028-09-01');
CREATE TABLE bookings_2028_09 PARTITION OF bookings FOR VALUES FROM ('2028-09-01') TO ('2028-10-01');
CREATE TABLE bookings_2028_10 PARTITION OF bookings FOR VALUES FROM ('2028-10-01') TO ('2028-11-01');
CREATE TABLE bookings_2028_11 PARTITION OF bookings FOR VALUES FROM ('2028-11-01') TO ('2028-12-01');
CREATE TABLE bookings_2028_12 PARTITION OF bookings FOR VALUES FROM ('2028-12-01') TO ('2029-01-01');

-- Create indexes
CREATE INDEX idx_bookings_user_id ON bookings(user_id);
CREATE INDEX idx_bookings_room_id ON bookings(room_id);
CREATE INDEX idx_bookings_package_id ON bookings(package_id);
CREATE INDEX idx_bookings_status ON bookings(status);
CREATE INDEX idx_bookings_dates ON bookings(check_in_date, check_out_date);
CREATE INDEX idx_bookings_check_in ON bookings(check_in_date);

-- Add comments
COMMENT ON TABLE bookings IS 'Customer bookings partitioned by check_in_date';
COMMENT ON COLUMN bookings.status IS 'Booking status: PENDING, CONFIRMED, CANCELLED, COMPLETED';
COMMENT ON COLUMN bookings.room_id IS 'Reference to room (NULL if package booking)';
COMMENT ON COLUMN bookings.package_id IS 'Reference to package (NULL if room-only booking)';

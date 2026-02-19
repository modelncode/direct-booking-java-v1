-- Create reviews table
CREATE TABLE reviews (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    booking_id BIGINT NOT NULL,
    hotel_id BIGINT REFERENCES hotels(id) ON DELETE CASCADE,
    package_id BIGINT REFERENCES packages(id) ON DELETE SET NULL,
    rating INT NOT NULL,
    title VARCHAR(200),
    comment TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_rating CHECK (rating >= 1 AND rating <= 5),
    CONSTRAINT uq_review_booking UNIQUE (booking_id)
);

-- Create indexes
CREATE INDEX idx_reviews_user_id ON reviews(user_id);
CREATE INDEX idx_reviews_hotel_id ON reviews(hotel_id);
CREATE INDEX idx_reviews_package_id ON reviews(package_id);
CREATE INDEX idx_reviews_rating ON reviews(rating DESC);
CREATE INDEX idx_reviews_created_at ON reviews(created_at DESC);

-- Add comments
COMMENT ON TABLE reviews IS 'Customer reviews for hotels and packages';
COMMENT ON COLUMN reviews.rating IS 'Rating from 1 to 5 stars';
COMMENT ON COLUMN reviews.booking_id IS 'Associated booking (one review per booking)';
COMMENT ON COLUMN reviews.package_id IS 'Package being reviewed (NULL for room-only bookings)';

-- Create function to update hotel rating
CREATE OR REPLACE FUNCTION update_hotel_rating()
RETURNS TRIGGER AS $$
BEGIN
    UPDATE hotels
    SET rating = (
        SELECT COALESCE(AVG(rating), 0)
        FROM reviews
        WHERE hotel_id = NEW.hotel_id
    ),
    review_count = (
        SELECT COUNT(*)
        FROM reviews
        WHERE hotel_id = NEW.hotel_id
    )
    WHERE id = NEW.hotel_id;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Create trigger to auto-update hotel rating
CREATE TRIGGER trg_update_hotel_rating
AFTER INSERT OR UPDATE OR DELETE ON reviews
FOR EACH ROW
EXECUTE FUNCTION update_hotel_rating();

-- Add comment
COMMENT ON FUNCTION update_hotel_rating IS 'Automatically updates hotel average rating and review count when reviews are added/updated/deleted';

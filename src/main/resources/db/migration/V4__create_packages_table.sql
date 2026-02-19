-- Create packages table
CREATE TABLE packages (
    id BIGSERIAL PRIMARY KEY,
    hotel_id BIGINT NOT NULL REFERENCES hotels(id) ON DELETE CASCADE,
    package_type VARCHAR(50) NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    base_price DECIMAL(10, 2) NOT NULL,
    discount_percentage DECIMAL(5, 2) DEFAULT 0.00,
    services JSONB DEFAULT '{}'::jsonb,
    activities JSONB DEFAULT '{}'::jsonb,
    partnerships JSONB DEFAULT '{}'::jsonb,
    min_nights INT NOT NULL DEFAULT 1,
    max_nights INT,
    valid_from DATE NOT NULL,
    valid_until DATE NOT NULL,
    is_active BOOLEAN DEFAULT true,
    images TEXT[] DEFAULT ARRAY[]::TEXT[],
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_package_type CHECK (package_type IN ('ROMANCE', 'FAMILY', 'BUSINESS', 'WELLNESS', 'SEASONAL')),
    CONSTRAINT chk_package_base_price CHECK (base_price > 0),
    CONSTRAINT chk_discount CHECK (discount_percentage >= 0 AND discount_percentage <= 100),
    CONSTRAINT chk_min_nights CHECK (min_nights > 0),
    CONSTRAINT chk_max_nights CHECK (max_nights IS NULL OR max_nights >= min_nights),
    CONSTRAINT chk_valid_dates CHECK (valid_until > valid_from)
);

-- Create indexes
CREATE INDEX idx_packages_hotel_id ON packages(hotel_id);
CREATE INDEX idx_packages_type ON packages(package_type);
CREATE INDEX idx_packages_active ON packages(is_active);
CREATE INDEX idx_packages_valid_dates ON packages(valid_from, valid_until);
CREATE INDEX idx_packages_services ON packages USING GIN (services);

-- Add comments
COMMENT ON TABLE packages IS 'Package deals combining rooms and services';
COMMENT ON COLUMN packages.package_type IS 'Package category: ROMANCE, FAMILY, BUSINESS, WELLNESS, SEASONAL';
COMMENT ON COLUMN packages.services IS 'JSONB field for included services (breakfast, dinner, spa)';
COMMENT ON COLUMN packages.activities IS 'JSONB field for included activities (golf, pool, fitness)';
COMMENT ON COLUMN packages.partnerships IS 'JSONB field for partner services (car rental, tours)';

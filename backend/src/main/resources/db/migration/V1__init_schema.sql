CREATE TABLE users (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE species (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    common_name VARCHAR(100) NOT NULL,
    scientific_name VARCHAR(150) NOT NULL UNIQUE,
    water_type VARCHAR(20) NOT NULL,
    min_temp_f NUMERIC(4,1) NOT NULL,
    max_temp_f NUMERIC(4,1) NOT NULL,
    min_ph NUMERIC(3,1) NOT NULL,
    max_ph NUMERIC(3,1) NOT NULL,
    min_tank_gallons INTEGER NOT NULL,
    adult_size_in NUMERIC(4,1) NOT NULL,
    temperament VARCHAR(20) NOT NULL,
    reef_safe BOOLEAN,
    CONSTRAINT chk_species_water_type
        CHECK (water_type IN ('FRESHWATER', 'SALTWATER', 'BRACKISH')),
    CONSTRAINT chk_species_temperament
        CHECK (temperament IN ('PEACEFUL', 'SEMI_AGGRESSIVE', 'AGGRESSIVE')),
    CONSTRAINT chk_species_temp_range CHECK (min_temp_f <= max_temp_f),
    CONSTRAINT chk_species_ph_range
        CHECK (min_ph >= 0 AND max_ph <= 14 AND min_ph <= max_ph),
    CONSTRAINT chk_species_min_gallons CHECK (min_tank_gallons > 0),
    CONSTRAINT chk_species_adult_size CHECK (adult_size_in > 0),
    CONSTRAINT chk_species_reef_safe
        CHECK (reef_safe IS NULL OR water_type = 'SALTWATER')
);

CREATE TABLE tanks (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    volume_gallons NUMERIC(6,1) NOT NULL,
    water_type VARCHAR(20) NOT NULL,
    equipment_notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uq_tanks_user_name UNIQUE (user_id, name),
    CONSTRAINT chk_tanks_volume CHECK (volume_gallons >= 0.5),
    CONSTRAINT chk_tanks_water_type
        CHECK (water_type IN ('FRESHWATER', 'SALTWATER', 'BRACKISH'))
);

CREATE TABLE stocking_events (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tank_id BIGINT NOT NULL REFERENCES tanks (id) ON DELETE CASCADE,
    species_id BIGINT NOT NULL REFERENCES species (id) ON DELETE RESTRICT,
    quantity_change INTEGER NOT NULL,
    event_type VARCHAR(20) NOT NULL,
    event_date DATE NOT NULL,
    notes TEXT,
    CONSTRAINT chk_stocking_event_type
        CHECK (event_type IN ('ADDED', 'DIED', 'REHOMED')),
    CONSTRAINT chk_stocking_quantity_sign CHECK (
        (event_type = 'ADDED' AND quantity_change > 0)
        OR (event_type IN ('DIED', 'REHOMED') AND quantity_change < 0)
    )
);

CREATE TABLE water_readings (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tank_id BIGINT NOT NULL REFERENCES tanks (id) ON DELETE CASCADE,
    measured_at TIMESTAMPTZ NOT NULL,
    temperature_f NUMERIC(4,1),
    ph NUMERIC(4,2),
    ammonia_ppm NUMERIC(5,2),
    nitrite_ppm NUMERIC(5,2),
    nitrate_ppm NUMERIC(6,2),
    CONSTRAINT chk_readings_ph CHECK (ph >= 0 AND ph <= 14),
    CONSTRAINT chk_readings_ammonia CHECK (ammonia_ppm >= 0),
    CONSTRAINT chk_readings_nitrite CHECK (nitrite_ppm >= 0),
    CONSTRAINT chk_readings_nitrate CHECK (nitrate_ppm >= 0)
);

CREATE INDEX idx_stocking_events_tank_species
    ON stocking_events (tank_id, species_id);
CREATE INDEX idx_stocking_events_species
    ON stocking_events (species_id);
CREATE INDEX idx_water_readings_tank_measured
    ON water_readings (tank_id, measured_at);
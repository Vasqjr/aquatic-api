-- Enable UUID generation (PostgreSQL built-in)
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
    id BIGINT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE species (
    id BIGINT PRIMARY KEY,
    common_name VARCHAR(100) NOT NULL,
    scientific_name VARCHAR(150) UNIQUE NOT NULL,
    water_type VARCHAR(20),
    min_temp_f NUMERIC(4,1) NOT NULL,
    max_temp_f NUMERIC(4,1) NOT NULL,
    CHECK (min_temp_f <= max_temp_f),
    min_ph NUMERIC(3,1) NOT NULL,
    max_ph NUMERIC(3,1) NOT NULL,
    CHECK (min_ph <= max_ph),
    min_tank_gallons INTEGER NOT NULL,
    adult_size_in NUMERIC(4,1) NOT NULL,
    temperament VARCHAR(20),
    reef_safe BOOLEAN
);

CREATE TABLE tanks (
    id BIGINT PRIMARY KEY,
    user_id BIGINT REFERENCES users (id),
    name VARCHAR(100) NOT NULL,
    volume_gallons NUMERIC(6,1) NOT NULL,
    water_type VARCHAR(20) NOT NULL,
    equipment_notes TEXT,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE stocking_events (
    id BIGINT PRIMARY KEY,
    tank_id BIGINT REFERENCES tanks (id),
    species_id BIGINT REFERENCES species (id),
    quantity_change INTEGER NOT NULL,
    event_type VARCHAR(20),
    event_date DATE NOT NULL,
    notes TEXT
);

CREATE TABLE water_readings (
    id BIGINT PRIMARY KEY,
    tank_id BIGINT REFERENCES tanks (id),
    measured_at TIMESTAMPTZ NOT NULL,
    temperature_f NUMERIC(4,1),
    ph NUMERIC(4,2),
    ammonia_ppm NUMERIC(5,2),
    nitrite_ppm NUMERIC(5,2),
    nitrate_ppm NUMERIC(6,2)
);
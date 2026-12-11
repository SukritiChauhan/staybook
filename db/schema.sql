-- StayBook database schema
-- Run on an EMPTY database to recreate everything:
--   createdb staybook && psql staybook -f db/schema.sql

CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE TABLE hotels (
                        id    SERIAL PRIMARY KEY,
                        name  VARCHAR(100) NOT NULL,
                        city  VARCHAR(50)  NOT NULL
);

CREATE TABLE rooms (
                       id               SERIAL PRIMARY KEY,
                       hotel_id         INT NOT NULL REFERENCES hotels(id),
                       room_number      VARCHAR(10) NOT NULL,
                       price_per_night  NUMERIC(8,2),
                       CONSTRAINT unique_room UNIQUE (hotel_id, room_number),
                       CONSTRAINT rooms_price_positive CHECK (price_per_night > 0)
);

CREATE INDEX idx_rooms_hotel ON rooms(hotel_id);

CREATE TABLE bookings (
                          id          SERIAL PRIMARY KEY,
                          room_id     INT NOT NULL REFERENCES rooms(id),
                          guest_name  VARCHAR(100) NOT NULL,
                          check_in    DATE NOT NULL,
                          check_out   DATE NOT NULL,
                          status      VARCHAR(20) NOT NULL DEFAULT 'CONFIRMED',
                          created_at  TIMESTAMP NOT NULL DEFAULT now(),
                          CONSTRAINT bookings_dates_valid CHECK (check_out > check_in),

    -- Safety net: no two CONFIRMED bookings for the same room may overlap
                          CONSTRAINT no_overlapping_bookings
                              EXCLUDE USING gist (
            room_id WITH =,
            daterange(check_in, check_out, '[)') WITH &&
        ) WHERE (status = 'CONFIRMED')
);

CREATE INDEX idx_bookings_room_dates ON bookings(room_id, check_in, check_out);
CREATE TABLE residences (
    residence_id BIGINT PRIMARY KEY CHECK (residence_id > 0),
    city VARCHAR(100) NOT NULL CHECK (btrim(city) <> ''),
    district VARCHAR(100) NOT NULL CHECK (btrim(district) <> ''),
    neighborhood VARCHAR(100) NOT NULL CHECK (btrim(neighborhood) <> ''),
    active BOOLEAN NOT NULL
);

CREATE TABLE buildings (
    id VARCHAR(10) PRIMARY KEY,
    name VARCHAR(64),
    category VARCHAR(16) NOT NULL,
    city VARCHAR(32) NOT NULL,
    district VARCHAR(32) NOT NULL,
    neighborhood VARCHAR(64) NOT NULL,
    street VARCHAR(64) NOT NULL,
    exterior_door VARCHAR(8) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL
);

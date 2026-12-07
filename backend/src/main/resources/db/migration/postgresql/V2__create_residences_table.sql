CREATE SEQUENCE citizen_residence_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE addresses (
    id VARCHAR(10) PRIMARY KEY,
    city VARCHAR(32) NOT NULL,
    district VARCHAR(32) NOT NULL,
    neighborhood VARCHAR(64) NOT NULL,
    street VARCHAR(64) NOT NULL,
    exterior_door VARCHAR(8) NOT NULL,
    interior_door VARCHAR(8),
    address_type VARCHAR(16) NOT NULL
);

CREATE TABLE citizen_residences (
    id BIGINT PRIMARY KEY,
    citizen_id VARCHAR(11) NOT NULL REFERENCES citizens(id),
    address_id VARCHAR(10) NOT NULL REFERENCES addresses(id),
    residence_type VARCHAR(16) NOT NULL,
    status VARCHAR(16) NOT NULL,
    reviewed_by_officer_id VARCHAR(11),
    rejection_reason VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL,
    reviewed_at TIMESTAMPTZ
);

CREATE INDEX idx_citizen_residences_citizen_id ON citizen_residences(citizen_id);

-- CREATE UNIQUE INDEX uq_citizen_single_primary_residence
--    ON citizen_residences(citizen_id)
--    WHERE residence_type = 'PRIMARY' AND status = 'APPROVED';

CREATE SEQUENCE citizen_residence_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE citizen_residences (
    id BIGINT PRIMARY KEY,
    citizen_id VARCHAR(11) NOT NULL REFERENCES citizens(id),
    building_id VARCHAR(10) NOT NULL REFERENCES buildings(id),
    interior_door VARCHAR(10),
    status VARCHAR(16) NOT NULL,
    reviewed_by_officer_id VARCHAR(11) NOT NULL REFERENCES citizens(id),
    rejection_reason VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL,
    reviewed_at TIMESTAMPTZ
);

CREATE INDEX idx_citizen_residences_citizen_id ON citizen_residences(citizen_id);


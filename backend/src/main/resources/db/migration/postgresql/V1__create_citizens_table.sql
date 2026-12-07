CREATE TABLE citizens (
    citizen_id VARCHAR(11) PRIMARY KEY,
    first_name VARCHAR(32) NOT NULL,
    last_name VARCHAR(16) NOT NULL,
    status VARCHAR(16) NOT NULL,
    birth_date TIMESTAMPTZ NOT NULL,
    version BIGINT NOT NULL DEFAULT 0
);

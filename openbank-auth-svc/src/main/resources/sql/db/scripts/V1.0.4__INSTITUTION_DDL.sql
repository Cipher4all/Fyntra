CREATE TABLE institutions (
    id UUID PRIMARY KEY,

    name VARCHAR(150) NOT NULL,

    code VARCHAR(50) NOT NULL,

    type VARCHAR(50) NOT NULL,

    logo_url VARCHAR(500),

    country VARCHAR(10) NOT NULL DEFAULT 'IN',

    ifsc_prefix VARCHAR(20),

    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_institution_code UNIQUE (code)
);

CREATE INDEX idx_institutions_name
    ON institutions(name);

CREATE INDEX idx_institutions_type
    ON institutions(type);

CREATE INDEX idx_institutions_status
    ON institutions(status);
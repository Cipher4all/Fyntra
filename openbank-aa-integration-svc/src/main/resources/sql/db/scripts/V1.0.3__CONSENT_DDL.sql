CREATE TABLE consents (
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,
    connection_id UUID NOT NULL,

    external_consent_id VARCHAR(200),

    status VARCHAR(30) NOT NULL,

    consent_type VARCHAR(50),
    purpose VARCHAR(500),

    valid_from TIMESTAMP,
    valid_until TIMESTAMP,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_consent_connection
        FOREIGN KEY (connection_id)
        REFERENCES bank_connections(id)
        ON DELETE CASCADE,

    CONSTRAINT chk_consent_status
        CHECK (
            status IN (
                'REQUESTED',
                'PENDING',
                'APPROVED',
                'REJECTED',
                'REVOKED',
                'EXPIRED'
            )
        )
);

CREATE INDEX idx_consent_user
    ON consents(user_id);

CREATE INDEX idx_consent_connection
    ON consents(connection_id);

CREATE INDEX idx_consent_status
    ON consents(status);

CREATE INDEX idx_consent_external
    ON consents(external_consent_id);
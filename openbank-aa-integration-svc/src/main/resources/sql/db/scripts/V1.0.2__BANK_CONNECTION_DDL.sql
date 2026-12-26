CREATE TABLE bank_connections (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    institution_code VARCHAR(50) NOT NULL,
    fip_id VARCHAR(150) NOT NULL,
    aa_provider VARCHAR(100) NOT NULL,

    status VARCHAR(30) NOT NULL,

    external_connection_id VARCHAR(200),
    failure_reason VARCHAR(500),

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_bank_connection_status
        CHECK (
            status IN (
                'DISCOVERY_STARTED',
                'ACCOUNTS_FOUND',
                'LINKING_REQUIRED',
                'LINKED',
                'CONSENT_PENDING',
                'ACTIVE',
                'FAILED',
                'DISCONNECTED'
            )
        )
);

CREATE INDEX idx_bank_connection_user
    ON bank_connections(user_id);

CREATE INDEX idx_bank_connection_institution
    ON bank_connections(institution_code);

CREATE INDEX idx_bank_connection_status
    ON bank_connections(status);

CREATE INDEX idx_bank_connection_external
    ON bank_connections(external_connection_id);
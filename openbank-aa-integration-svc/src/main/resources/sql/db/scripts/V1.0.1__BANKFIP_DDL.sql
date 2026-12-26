CREATE TABLE bank_fip (
    id UUID PRIMARY KEY,
    institution_code VARCHAR(50) NOT NULL,
    fip_id VARCHAR(150) NOT NULL,
    aa_provider VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_fip_mapping_institution
        UNIQUE (institution_code)
);

CREATE INDEX idx_fip_mapping_fip_id
    ON fip_mappings(fip_id);

CREATE INDEX idx_fip_mapping_active
    ON fip_mappings(active);
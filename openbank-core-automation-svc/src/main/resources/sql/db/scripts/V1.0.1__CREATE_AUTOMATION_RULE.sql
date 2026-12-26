CREATE TABLE automation_rules (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id             UUID          NOT NULL,
    rule_name           VARCHAR(150)  NOT NULL,
    trigger_type        VARCHAR(30)   NOT NULL,
    condition           JSONB,
    actions             JSONB,
    cron_expression     VARCHAR(50),
    next_run_at         TIMESTAMP,
    last_run_at         TIMESTAMP,
    status              VARCHAR(20)   NOT NULL DEFAULT 'ACTIVE',
    created_on          TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_on          TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    enabled_on          TIMESTAMP,
    disabled_on         TIMESTAMP,
    last_updated_by     VARCHAR(100),

    CONSTRAINT chk_automation_rules_trigger_type
        CHECK (trigger_type IN ('TRANSACTION_CREATED', 'SCHEDULE', 'BALANCE_THRESHOLD')),
    CONSTRAINT chk_automation_rules_status
        CHECK (status IN ('ACTIVE', 'INACTIVE'))
);

-- Lookups by owner, e.g. "list my automation rules"
CREATE INDEX idx_automation_rules_user_id ON automation_rules (user_id);

-- The Kafka consumer's hot-path query: find active rules for a trigger type
CREATE INDEX idx_automation_rules_trigger_active
    ON automation_rules (trigger_type)
    WHERE status = 'ACTIVE';

-- The scheduler's hot-path query: find schedule-triggered rules due to run
CREATE INDEX idx_automation_rules_next_run
    ON automation_rules (next_run_at)
    WHERE trigger_type = 'SCHEDULE' AND status = 'ACTIVE';
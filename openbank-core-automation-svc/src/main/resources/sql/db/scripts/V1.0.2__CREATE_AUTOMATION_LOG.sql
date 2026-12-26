CREATE TABLE automation_logs (
    id                      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rule_id                 BIGINT        NOT NULL REFERENCES automation_rules (id),
    triggered_by_event_id   VARCHAR(150)  NOT NULL,
    status                  VARCHAR(20)   NOT NULL,
    error_message           TEXT,
    executed_at             TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_automation_logs_status
        CHECK (status IN ('SUCCESS', 'FAILED', 'SKIPPED')),

    -- Idempotency at the DB level: the same Kafka event can never produce
    -- two log rows for the same rule, even under concurrent redelivery.
    CONSTRAINT uk_automation_logs_rule_event
        UNIQUE (rule_id, triggered_by_event_id)
);

CREATE INDEX idx_automation_logs_rule_id ON automation_logs (rule_id);
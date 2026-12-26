CREATE TABLE budget_categories (
    id UUID PRIMARY KEY,

    budget_id UUID NOT NULL,

    category_id UUID NOT NULL,

    limit NUMERIC(19,2) NOT NULL,

    alert_threshold NUMERIC(5,2) NOT NULL DEFAULT 80.00,

    rollover_enabled BOOLEAN NOT NULL DEFAULT FALSE,

    CONSTRAINT fk_budget_category_budget
        FOREIGN KEY (budget_id)
        REFERENCES budgets(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_budget_category
        UNIQUE (budget_id, category_id),

    CONSTRAINT chk_budget_category_limit
        CHECK (limit > 0),

    CONSTRAINT chk_alert_threshold
        CHECK (
            alert_threshold > 0
            AND alert_threshold <= 100
        )
);

CREATE INDEX idx_budget_category_budget
    ON budget_categories(budget_id);

CREATE INDEX idx_budget_category_category
    ON budget_categories(category_id);
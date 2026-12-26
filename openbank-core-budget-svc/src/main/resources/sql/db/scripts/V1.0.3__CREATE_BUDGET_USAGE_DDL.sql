CREATE TABLE budget_usage (
    id UUID PRIMARY KEY,

    budget_id UUID NOT NULL,

    category_id UUID NOT NULL,

    period_start DATE NOT NULL,

    period_end DATE NOT NULL,

    spent_amount NUMERIC(19,2) NOT NULL DEFAULT 0,

    transaction_count BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT uk_budget_usage_period
        UNIQUE (
            budget_id,
            category_id,
            period_start
        ),

    CONSTRAINT chk_spent_amount
        CHECK (spent_amount >= 0),

    CONSTRAINT chk_transaction_count
        CHECK (transaction_count >= 0)
);

CREATE INDEX idx_budget_usage_budget
    ON budget_usage(budget_id);

CREATE INDEX idx_budget_usage_category
    ON budget_usage(category_id);CREATE TABLE budget_usage (
    id UUID PRIMARY KEY,

    budget_id UUID NOT NULL,

    category_id UUID NOT NULL,

    period_start DATE NOT NULL,

    period_end DATE NOT NULL,

    spent_amount NUMERIC(19,2) NOT NULL DEFAULT 0,

    transaction_count BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT uk_budget_usage_period
        UNIQUE (
            budget_id,
            category_id,
            period_start
        ),

    CONSTRAINT chk_spent_amount
        CHECK (spent_amount >= 0),

    CONSTRAINT chk_transaction_count
        CHECK (transaction_count >= 0)
);

CREATE INDEX idx_budget_usage_budget
    ON budget_usage(budget_id);

CREATE INDEX idx_budget_usage_category
    ON budget_usage(category_id);
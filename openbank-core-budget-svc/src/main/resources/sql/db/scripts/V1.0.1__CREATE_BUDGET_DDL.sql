CREATE TABLE budgets (
    id UUID PRIMARY KEY,

    user_id UUID NOT NULL,

    name VARCHAR(100) NOT NULL,

    total_limit NUMERIC(19,2) NOT NULL,

    currency VARCHAR(3) NOT NULL DEFAULT 'INR',

    period VARCHAR(20) NOT NULL,

    start_date DATE NOT NULL,

    end_date DATE NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_budget_limit
        CHECK (total_limit > 0),

    CONSTRAINT chk_budget_dates
        CHECK (end_date >= start_date)
);

CREATE INDEX idx_budget_user
    ON budgets(user_id);

CREATE INDEX idx_budget_status
    ON budgets(status);
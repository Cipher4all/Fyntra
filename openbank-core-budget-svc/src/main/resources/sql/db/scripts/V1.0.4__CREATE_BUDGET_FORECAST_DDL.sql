CREATE TABLE budget_forecasts (
    id UUID PRIMARY KEY,

    budget_id UUID NOT NULL,

    category_id UUID,

    forecast_date DATE NOT NULL,

    current_spend NUMERIC(19,2) NOT NULL,

    projected_spend NUMERIC(19,2) NOT NULL,

    projected_overrun NUMERIC(19,2) NOT NULL DEFAULT 0,

    confidence_percentage NUMERIC(5,2),

    generated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_current_spend
        CHECK (current_spend >= 0),

    CONSTRAINT chk_projected_spend
        CHECK (projected_spend >= 0),

    CONSTRAINT chk_projected_overrun
        CHECK (projected_overrun >= 0),

    CONSTRAINT chk_forecast_confidence
        CHECK (
            confidence_percentage IS NULL
            OR (
                confidence_percentage >= 0
                AND confidence_percentage <= 100
            )
        )
);

CREATE INDEX idx_forecast_budget_category
    ON budget_forecasts(budget_id, category_id);
package com.tenet.ob.core.budget.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "budget_forecasts",
    indexes = {
        @Index(
            name = "idx_forecast_budget_category",
            columnList = "budget_id, category_id"
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetForecast {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "budget_id", nullable = false)
    private UUID budgetId;

    @Column(name = "category_id")
    private UUID categoryId;

    @Column(name = "forecast_date", nullable = false)
    private LocalDate forecastDate;

    @Column(
        name = "current_spend",
        nullable = false,
        precision = 19,
        scale = 2
    )
    private BigDecimal currentSpend;

    @Column(
        name = "projected_spend",
        nullable = false,
        precision = 19,
        scale = 2
    )
    private BigDecimal projectedSpend;

    @Column(
        name = "projected_overrun",
        nullable = false,
        precision = 19,
        scale = 2
    )
    private BigDecimal projectedOverrun;

    @Column(name = "confidence_percentage", precision = 5, scale = 2)
    private BigDecimal confidencePercentage;

    @Column(name = "generated_at", nullable = false)
    private LocalDateTime generatedAt;
}

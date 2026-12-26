package com.tenet.ob.core.budget.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(
    name = "budget_categories",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_budget_category",
            columnNames = {"budget_id", "category_id"}
        )
    },
    indexes = {
        @Index(name = "idx_budget_category_budget", columnList = "budget_id"),
        @Index(name = "idx_budget_category_category", columnList = "category_id")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "budget_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_budget_category_budget")
    )
    private Budget budget;

    /**
     * Reference to Category owned by Banking Service.
     */
    @Column(name = "category_id", nullable = false)
    private UUID categoryId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal limit;

    /**
     * Example:
     * 80 means alert when 80% of category budget is consumed.
     */
    @Column(name = "alert_threshold", nullable = false, precision = 5, scale = 2)
    private BigDecimal alertThreshold;

    @Column(name = "rollover_enabled", nullable = false)
    private boolean rolloverEnabled;
}

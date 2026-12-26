package com.tenet.ob.core.insight.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.fasterxml.jackson.databind.JsonNode;
import com.tenet.ob.core.insight.enums.InsightSeverity;
import com.tenet.ob.core.insight.enums.InsightType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "financial_insights")
@Getter
@Setter
@NoArgsConstructor
@ToString
@AllArgsConstructor
public class FinancialInsight {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "user_id", nullable = false)
	    private Long userId;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private InsightType type;

	    @Column(nullable = false, length = 200)
	    private String title;

	    @Column(nullable = false, length = 2000)
	    private String description;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private InsightSeverity severity;

	    @Column(name = "period_start")
	    private LocalDateTime periodStart;

	    @Column(name = "period_end")
	    private LocalDateTime periodEnd;

	    @JdbcTypeCode(SqlTypes.JSON)
	    @Column(name= "metadata", columnDefinition = "json")
	    private JsonNode metadata;

	    @Column(name = "generated_at", nullable = false)
	    private LocalDateTime generatedAt;
}

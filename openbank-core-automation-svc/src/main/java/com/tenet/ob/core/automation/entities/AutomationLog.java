package com.tenet.ob.core.automation.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.json.simple.JSONObject;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tenet.ob.core.automation.enums.AuditOperation;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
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
@Table(name = "automation_logs")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class AutomationLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@Column(name = "RULE_ID")
	private AutomationRule rule;

    @Enumerated(EnumType.STRING)
	@Column(name = "OPERATION", nullable = false, length = 30)
	private AuditOperation operation;

    @JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "AUTOMATION_RULE_JSON", columnDefinition = "JSON")
	private JSONObject automationRuleJson;

    @Column(name = "CREATED_BY", nullable = false)
    private String createdBy;
    
	@Column(name = "LAST_MODIFIED_BY")
	private String lastModifiedBy;
	
	@Column(name = "CREATED_AT")
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime createdAt;
	
	@Column(name = "LAST_UPDATED_AT")
	private LocalDateTime lastUpdatedAt;

	@Column(name = "SUMMARY")
	private String Summary;
	
	
}

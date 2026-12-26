package com.tenet.ob.core.automation.entities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "automation_rules")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class AutomationRule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@Column(name = "USER_ID", nullable = false)
	private UUID userId;

	@Column(name = "RULE_NAME", nullable = false)
	private String ruleName;

	@JsonProperty("condition")
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "CONDITION", columnDefinition = "json")
	private JsonNode condition;

	@JsonProperty("actions")
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "ACTIONS", columnDefinition = "json")
	private JsonNode actions;

	@Column(name = "STATUS", nullable = false)
	private String status;

	@CreationTimestamp
	@Column(name = "CREATED_ON", nullable = false, updatable = false)
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime createdOn;

	@UpdateTimestamp
	@Column(name = "UPDATED_ON", nullable = false)
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime updatedOn;

	@Column(name = "ENABLED_ON")
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime enabledOn;

	@Column(name = "DISABLED_ON")
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime disabledOn;

	@Column(name = "LAST_UPDATED_BY")
	private String lastUpdatedBy;
}
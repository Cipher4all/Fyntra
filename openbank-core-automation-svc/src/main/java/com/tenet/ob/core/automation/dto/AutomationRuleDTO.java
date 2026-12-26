package com.tenet.ob.core.automation.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public class AutomationRuleDTO {

	private Long id;
	
	private String userId;
	
	String name;
	
	String description;
	
	boolean status;
		
	private RuleNodeDTO rule;
	
	private ActionDto action;
	
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime createdOn;
	
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime updatedOn;
	
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime enabledOn;
	
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime disabledOn;
		
	private String lastUpdatedBy;

}
 
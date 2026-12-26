package com.tenet.ob.core.automation.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tenet.ob.core.automation.service.AutomationService;

import jakarta.validation.Valid;

@Validated
@CrossOrigin
@RequestMapping("/v1")
public class AutomationController {
	
	private static final Logger logger = LoggerFactory.getLogger(AutomationController.class);
	
	private final AutomationService automationService;
	
	public AutomationController(AutomationService automationService) {
		this.automationService = automationService;
	}
	
	@PostMapping(value = "/automation-rules", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<AutomationRulesDTO> createAutomationRules(
			@Valid @RequestBody AutomationRulesRequest automationRulesRequest,
			@RequestHeader(name = "X-User-Id", required = true) String userId) throws JsonProcessingException {
		logger.info("Request recieved for creating alarm Automation rules: {}",
				new ObjectMapper().writeValueAsString(automationRulesRequest));
		return automationService.createAutomationRules(automationRulesRequest, userId);
	}

	@GetMapping(value = "/Automation-rules", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<AutomationResponse> getAutomationRules(@Valid AutomationSearchFilter AutomationSearchFilter,
			@PageableDefault(page = 0, size = 1000) @SortDefaults({
					@SortDefault(sort = "id", direction = Direction.DESC) }) Pageable pageable,
			HttpServletRequest request) {
		ValidatingFilterParameters.validateFilterFields(request);
		logInfo("Request received for fetching alarm Automation rules based on : {}",
				String.valueOf(AutomationSearchFilter));
		List<AutomationRules> alarmAutomationRules = automationService.get(AutomationSearchFilter, pageable);
		return AutomationMapper.mapAutomationResponseList(alarmAutomationRules);
	}

	@PutMapping(value = "/Automation-rules/{ruleId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<AutomationRulesDTO> updateAutomationRules(@PathVariable("ruleId") Long ruleId,
			@Valid @RequestBody AutomationRulesRequest AutomationRulesRequest,
			@RequestHeader(name = "X-User-Id", required = true) String userId) throws JsonProcessingException {
		logger.info("Request recieved to update alarm Automation rule values : {} for {} ",
				new ObjectMapper().writeValueAsString(AutomationRulesRequest), ruleId);
		return automationService.updateAutomationRules(ruleId, AutomationRulesRequest, userId);
	}

	@DeleteMapping(value = "/Automation-rules/{ruleId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Object> deleteAutomationRule(@PathVariable("ruleId") Long ruleId) {
		logger.info("Request recieved to remove alarm Automation rule and associated audit logs for : {}", ruleId);
		return automationService.deleteAlarmAutomationRule(ruleId);
	}

	/* Get Automation rule based on id */
	@GetMapping(value = "/Automation-rules/{ruleId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<AutomationRules> fetchAutomationRuleById(@PathVariable("ruleId") Long ruleId) {
		return automationService.fetchAutomationRuleById(ruleId);
	}

	private void logInfo(String message, String value) {
		if (logger.isInfoEnabled()) {
			logger.info(message, LogSanitizer.sanitize(value));
		}
	}

	
}

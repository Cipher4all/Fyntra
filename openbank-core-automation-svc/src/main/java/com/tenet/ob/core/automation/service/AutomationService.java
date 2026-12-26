package com.tenet.ob.core.automation.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.tenet.ob.core.automation.dto.AutomationRuleDTO;
import com.tenet.ob.core.automation.dto.AutomationRuleRequest;
import com.tenet.ob.core.automation.entities.AutomationRule;

import jakarta.validation.Valid;

public interface AutomationService {

	ResponseEntity<AutomationRuleDTO> createAutomationRules(@Valid AutomationRuleRequest createAutomationRulesRequest, String boatId);
	
	List<AutomationRule> get(AutomationSearchFilter filter, Pageable pageable);

	ResponseEntity<AutomationRuleDTO> updateAutomationRules(Long ruleId,
			@Valid AutomationRuleRequest automationRulesRequest, String boatId);

	ResponseEntity<Object> deleteAlarmAutomationRule(Long alarmAutomationId);
	
	ResponseEntity<AutomationRule> fetchAutomationRuleById(Long ruleId);

}

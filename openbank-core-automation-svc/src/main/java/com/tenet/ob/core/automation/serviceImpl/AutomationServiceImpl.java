package com.tenet.ob.core.automation.serviceImpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.tenet.ob.core.automation.dto.AutomationRuleDTO;
import com.tenet.ob.core.automation.dto.AutomationRuleRequest;
import com.tenet.ob.core.automation.service.Alarm;
import com.tenet.ob.core.automation.service.AutomationRule;
import com.tenet.ob.core.automation.service.AutomationRules;
import com.tenet.ob.core.automation.service.AutomationSearchFilter;
import com.tenet.ob.core.automation.service.AutomationService;
import com.tenet.ob.core.automation.service.FaultEvent;
import com.tenet.ob.core.automation.service.List;
import com.tenet.ob.core.automation.service.Pageable;

import jakarta.validation.Valid;

@Service
public class AutomationServiceImpl implements AutomationService {

	private static final Logger logger = LoggerFactory.getLogger(AutomationServiceImpl.class);

	@Override
	public ResponseEntity<AutomationRuleDTO> createAutomationRules(
			@Valid AutomationRuleRequest createAutomationRulesRequest, String boatId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AutomationRules> get(AutomationSearchFilter filter, Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<AutomationRuleDTO> updateAutomationRules(Long ruleId,
			@Valid AutomationRuleRequest automationRulesRequest, String boatId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<Object> deleteAlarmAutomationRule(Long alarmAutomationId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Alarm checkAlarmEligibilityAndEscalate(Alarm alarm, FaultEvent faultEvent) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<AutomationRule> fetchAutomationRuleById(Long ruleId) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}

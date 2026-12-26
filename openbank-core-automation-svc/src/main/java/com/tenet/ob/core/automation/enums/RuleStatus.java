package com.tenet.ob.core.automation.enums;

import java.util.Arrays;
import java.util.Map;

import com.google.common.collect.Maps;

import jakarta.persistence.MapsId;
import lombok.Getter;

@Getter
public enum RuleStatus {

	ENABLED("enables"), DISABLED("disabled");

	private String status;
	
	private static final Map<String, RuleStatus> LOOKUP = Maps.uniqueIndex(Arrays.asList(RuleStatus.values()), RuleStatus::getStatus);

	private RuleStatus(final String status) {
		this.status = status;
	}
	
	public static RuleStatus fromValue(String value) {
		return LOOKUP.get(value);
	}
}

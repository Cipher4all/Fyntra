package com.tenet.ob.accountaggregator.enums;

import lombok.Getter;

@Getter
public enum BankConnectionStatus {

	 DISCOVERY_STARTED,
	    ACCOUNTS_FOUND,
	    LINKING_REQUIRED,
	    LINKED,
	    CONSENT_PENDING,
	    ACTIVE,
	    FAILED,
	    DISCONNECTED
}

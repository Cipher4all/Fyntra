package com.tenet.ob.core.accounts.dto.account;

import java.time.LocalDateTime;

import com.tenet.ob.core.accounts.enums.InstitutionStatus;

public record BankResponse(
	    Long institutionId,
	    String name,
	    String code,
	    InstitutionStatus status,
	    String message,
	    LocalDateTime createdAt,
	    LocalDateTime updatedAt) {

}

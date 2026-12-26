package com.tenet.ob.core.accounts.dto.account;

import java.time.LocalDateTime;

import com.tenet.ob.core.accounts.enums.InstitutionStatus;
import com.tenet.ob.core.accounts.enums.InstitutionType;

public record InstitutionResponse(
	    Long id,
	    String name,
	    String code,
	    InstitutionType type,
	    String logoUrl,
	    String country,
	    String ifscPrefix,
	    InstitutionStatus status,
	    LocalDateTime createdAt,
	    LocalDateTime updatedAt) {

}

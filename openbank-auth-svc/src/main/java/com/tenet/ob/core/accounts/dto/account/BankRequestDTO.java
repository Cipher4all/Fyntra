package com.tenet.ob.core.accounts.dto.account;

import org.hibernate.validator.constraints.URL;

import com.tenet.ob.core.accounts.enums.InstitutionStatus;
import com.tenet.ob.core.accounts.enums.InstitutionType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BankRequestDTO(
		
		    @NotBlank(message = "Institution name is required")
		    @Size(max = 150, message = "Institution name cannot exceed 150 characters")
		    String name,

		    @NotBlank(message = "Institution code is required")
		    @Size(max = 50, message = "Institution code cannot exceed 50 characters")
		    String code,

		    InstitutionType type,

		    @URL(message = "Logo URL must be valid")
		    @Size(max = 500, message = "Logo URL cannot exceed 500 characters")
		    String logoUrl,

		    @NotBlank(message = "Country is required")
		    @Size(max = 10, message = "Country cannot exceed 10 characters")
		    String country,

		    @Size(max = 20, message = "IFSC prefix cannot exceed 20 characters")
		    String ifscPrefix,

		    InstitutionStatus status) {
}

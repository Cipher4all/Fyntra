package com.tenet.ob.core.accounts.dto.transactions;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.tenet.ob.core.accounts.enums.TransactionStatus;
import com.tenet.ob.core.accounts.enums.TransactionType;

import jakarta.validation.constraints.DecimalMin;

public record TransactionFilterRequest(

		   	List<Long> categoryIds,

		    List<TransactionType> transactionTypes,

		    List<TransactionStatus> transactionStatuses,

		    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
		   	LocalDate fromDate,

		    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
		    LocalDate toDate,

		    @DecimalMin(value = "0.0", inclusive = true)
		    BigDecimal minAmount,
		    
	        @DecimalMin(value = "0.0", inclusive = true)
	        BigDecimal maxAmount,

	        String merchantName

) {
}
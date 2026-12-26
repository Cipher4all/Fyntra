package com.tenet.ob.core.accounts.dto.transactions;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.tenet.ob.core.accounts.enums.TransactionStatus;
import com.tenet.ob.core.accounts.enums.TransactionType;

public record TransactionResponse(
	       Long id,
	        Long accountId,
	        Long categoryId,
	        String name,
	        String externalTransactionId,
	        String merchantName,
	        String description,
	        BigDecimal amount,
	        String currency,
	        TransactionType transactionType,
	        TransactionStatus transactionStatus,
	        LocalDateTime transactionDate
	) {

}

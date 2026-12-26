package com.tenet.ob.core.accounts.dto.account;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BalanceResponse {

	private Long accountId;
	
	private BigDecimal balance;
	
	private String currency;
	
	private LocalDateTime lastUpdatedAt;
}

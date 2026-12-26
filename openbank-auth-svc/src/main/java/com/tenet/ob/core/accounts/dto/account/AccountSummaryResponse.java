package com.tenet.ob.core.accounts.dto.account;

import java.math.BigDecimal;
import java.util.List;

public record AccountSummaryResponse(
		BigDecimal totalBalance,
		String currency,
		int totalAccounts,
		int activeAccounts,
		int discconnectedAccounts,
		List<AccountSummaryItem> accounts) {}

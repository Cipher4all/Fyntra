package com.tenet.ob.core.accounts.dto.account;

import java.math.BigDecimal;

import com.tenet.ob.core.accounts.enums.AccountType;
import com.tenet.ob.core.accounts.enums.SyncStatus;

public record AccountSummaryItem(
        Long accountId,
        String institutionName,
        String maskedAccountNumber,
        AccountType accountType,
        BigDecimal balance,
        String currency,
        SyncStatus status
) {}

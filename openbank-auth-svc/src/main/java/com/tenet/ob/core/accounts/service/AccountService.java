package com.tenet.ob.core.accounts.service;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import com.tenet.ob.core.accounts.dto.account.AccountDTO;
import com.tenet.ob.core.accounts.dto.account.AccountRequest;
import com.tenet.ob.core.accounts.dto.account.AccountSummaryResponse;
import com.tenet.ob.core.accounts.dto.account.BalanceResponse;
import com.tenet.ob.core.accounts.entities.Account;
import com.tenet.ob.core.accounts.entities.Transactions;

public interface AccountService {

	ResponseEntity<List<Account>> getAccounts(String userId);
	
	ResponseEntity<Account> fetchAccountbyId(Long accountId);
	
	AccountSummaryResponse getAccountSummary(String userId);
	
	ResponseEntity<BalanceResponse> getBalance(Long accountId);
	
	List<Transactions> getTransactionsByAccount(Long accountId, Pageable pageable);
	
	ResponseEntity<AccountDTO> createAccount(@RequestBody AccountRequest request);
	
	ResponseEntity<AccountDTO> updateAccount(Long accountId, @RequestBody AccountRequest request);
	
	ResponseEntity<Object> removeAccount(Long accountId);
}

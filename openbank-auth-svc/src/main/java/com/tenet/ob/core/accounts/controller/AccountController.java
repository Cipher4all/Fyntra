package com.tenet.ob.core.accounts.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tenet.ob.core.accounts.dto.account.AccountSummaryResponse;
import com.tenet.ob.core.accounts.dto.account.BalanceResponse;
import com.tenet.ob.core.accounts.entities.Account;
import com.tenet.ob.core.accounts.entities.Transactions;
import com.tenet.ob.core.accounts.service.AccountService;

@RestController
@Validated
@CrossOrigin
@RequestMapping("/v1")
public class AccountController {

	private static final Logger logger = LoggerFactory.getLogger(AccountController.class);
	
	private final AccountService accountService;
	
	public AccountController(AccountService accountService) {
		super();
		this.accountService = accountService;
	}

	@GetMapping(value = "/accounts", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Account>> getAccounts(@RequestHeader("X-User-Id") String userId){
		return accountService.getAccounts(userId);
	}
	
	@GetMapping(value = "/accounts/{accountId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Account> fetchAccountbyId(@PathVariable("accountId") Long accountId){
		return accountService.fetchAccountbyId(accountId);
	}
	
	@GetMapping(value = "/accounts/{accountId}/balance", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BalanceResponse> fetchAccountBalance(@PathVariable("accountId") Long accountId){
		
	}
	
	@GetMapping(value = "/accounts/{accountId}/transactions", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Transactions> fetchTransactionsByAccount(@PathVariable("accountId") Long accountId){
		
	}
	
	@GetMapping(value = "/accounts/summary", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<AccountSummaryResponse> getAccountSummary(@RequestHeader("X-User-Id") String userId){
		var response = accountService.getAccountSummary(userId);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@DeleteMapping(value = "accounts/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Object> deleteAccount(@PathVariable("accountId") Long accountId) {
		logger.info("Request recieved to remove account info and associated audit logs for : {}", ruleId);
		return accountService.removeAccount(accountId);
	}

	
	
}

package com.tenet.ob.core.accounts.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tenet.ob.core.accounts.dto.transactions.TransactionFilterRequest;
import com.tenet.ob.core.accounts.dto.transactions.TransactionResponse;
import com.tenet.ob.core.accounts.entities.Transactions;
import com.tenet.ob.core.accounts.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/v1.0")
public class TransactionController {

	private static final Logger logger = LoggerFactory.getLogger(TransactionController.class);
	
	private final TransactionService transactionService;
	
	public TransactionController(TransactionService transactionService) {
		super();
		this.transactionService = transactionService;
	}

	@GetMapping(value = "/transaction")
	public ResponseEntity<List<Transactions>> getTransactions(@RequestHeader("X-User-Id") String userId){
		return transactionService.gettransactionsByUser(userId);
	}
	
	@GetMapping(value = "/transaction/{id}")
	public ResponseEntity<Transactions> getTransactionById(@PathVariable("id") Long id){
		return transactionService.gettransaction(id);
	}
	
	@GetMapping
	public ResponseEntity<List<TransactionResponse>> getTransactions(
	        @RequestHeader("X-User-Id") String userId,
	        @Valid TransactionFilterRequest filters) {

	    return ResponseEntity.ok(
	            transactionService.gettransactionByFilters(userId, filters)
	    );
	}
	
}

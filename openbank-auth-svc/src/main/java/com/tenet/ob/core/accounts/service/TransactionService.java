package com.tenet.ob.core.accounts.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import com.tenet.ob.core.accounts.dto.transactions.TransactionFilterRequest;
import com.tenet.ob.core.accounts.dto.transactions.TransactionResponse;
import com.tenet.ob.core.accounts.entities.Transactions;

public interface TransactionService {

	ResponseEntity<Transactions> gettransaction(Long id);
	
	ResponseEntity<List<Transactions>> gettransactionsByUser(String userId);
	
	List<TransactionResponse> gettransactionByFilters(String userId, TransactionFilterRequest filters);
}

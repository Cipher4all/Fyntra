package com.tenet.ob.core.accounts.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.tenet.ob.core.accounts.dto.account.AccountDTO;
import com.tenet.ob.core.accounts.dto.account.AccountRequest;
import com.tenet.ob.core.accounts.dto.account.AccountSummaryItem;
import com.tenet.ob.core.accounts.dto.account.AccountSummaryResponse;
import com.tenet.ob.core.accounts.dto.account.BalanceResponse;
import com.tenet.ob.core.accounts.entities.Account;
import com.tenet.ob.core.accounts.entities.Transactions;
import com.tenet.ob.core.accounts.enums.SyncStatus;
import com.tenet.ob.core.accounts.repository.AccountRepository;
import com.tenet.ob.core.accounts.repository.InstitutionRepsitory;
import com.tenet.ob.core.accounts.repository.TransactionRepository;
import com.tenet.ob.core.accounts.service.AccountService;

import jakarta.validation.Valid;

@Service
public class AccountServiceImpl implements AccountService {

	private static final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);
	
	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;
	private final InstitutionRepsitory institutionRepsitory;
	
	
	public AccountServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository,
			InstitutionRepsitory institutionRepsitory) {
		this.accountRepository = accountRepository;
		this.transactionRepository = transactionRepository;
		this.institutionRepsitory = institutionRepsitory;
	}

	@Override
	public ResponseEntity<List<Account>> getAccounts(String userId) {
		List<Account> accounts = accountRepository.findByUserId(userId);
		if(accounts.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
	    return new ResponseEntity<>(accounts, HttpStatus.OK);
	}

	@Override
	public ResponseEntity<Account> fetchAccountbyId(Long accountId) {
		Optional<Account> account = accountRepository.findById(accountId);
		if(!account.isPresent()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		Account acc = account.get();
	    return new ResponseEntity<>(acc, HttpStatus.OK);
	}

	@Override
	public AccountSummaryResponse getAccountSummary(String userId) {
		List<Account> accounts = accountRepository.findByUserId(userId);
		if(accounts.isEmpty()) {
			throw new ResourceNotFoundexception();
		}
		BigDecimal totalBalance = accounts.stream()
				.map(Account::getBalance)
				.filter(Objects::nonNull)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		int totalAccounts = accounts.size();
		int activeAccounts = (int) accounts.stream().
				filter(account -> account.getSyncStatus() == SyncStatus.ACTIVE)
				.count();
		int disconnectedAccounts = (int) accounts.stream().
				filter(account -> account.getSyncStatus() == SyncStatus.DISCONNECTED)
				.count();
		List<AccountSummaryItem> accountItems = accounts.stream()
	            .map(account -> new AccountSummaryItem(
	                    account.getId(),
	                    account.getInstitution().getName(),
	                    account.getAccNumber(),
	                    account.getAccountType(),
	                    account.getBalance(),
	                    account.getCurrency(),
	                    account.getSyncStatus()
	            ))
	            .toList();
		 return new AccountSummaryResponse(
		            totalBalance,
		            "INR",
		            totalAccounts,
		            activeAccounts,
		            disconnectedAccounts,
		            accountItems
		    );
		
	}

	@Override
	public ResponseEntity<BalanceResponse> getBalance(Long accountId) {
		BalanceResponse res = new BalanceResponse();
		Optional<Account> account = accountRepository.findById(accountId);
		if(account.isPresent()) {
			Account acc = account.get();
			res.setAccountId(accountId);
			res.setBalance(acc.getBalance());
			res.setCurrency(acc.getCurrency());
			res.setLastUpdatedAt(LocalDateTime.now());
			return new ResponseEntity<>(res, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
	}

	@Override
	public List<Transactions> getTransactionsByAccount(Long accountId, Pageable pageable) {
		try {
			return transactionRepository.findByAccountId(accountId, pageable);
		} catch (Exception e) {
			throw new RuntimeException();
		}
	}

	@Override
	public ResponseEntity<AccountDTO> createAccount(@Valid AccountRequest request) {
		
	}

	@Override
	public ResponseEntity<AccountDTO> updateAccount(Long accountId, AccountRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<Object> removeAccount(Long accountId) {
		if(!accountRepository.existsById(accountId)) {
			return new ResponseEntity<>("Account Info not found for : " + accountId,
					HttpStatus.BAD_REQUEST);

		}
		accountRepository.deleteById(accountId);
		return new ResponseEntity<>("Account info deleted successfully for:" + accountId, HttpStatus.OK);
	}

}

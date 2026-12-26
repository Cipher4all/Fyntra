package com.tenet.ob.core.accounts.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.tenet.ob.core.accounts.dto.transactions.TransactionFilterRequest;
import com.tenet.ob.core.accounts.dto.transactions.TransactionResponse;
import com.tenet.ob.core.accounts.entities.Category;
import com.tenet.ob.core.accounts.entities.Transactions;
import com.tenet.ob.core.accounts.repository.AccountRepository;
import com.tenet.ob.core.accounts.repository.TransactionRepository;
import com.tenet.ob.core.accounts.service.TransactionService;
import com.tenet.ob.core.accounts.util.TransactionSpecification;

import jakarta.validation.Valid;

@Service
public class TransactionServiceImpl implements TransactionService {

	private static final Logger logger = LoggerFactory.getLogger(TransactionServiceImpl.class);
	
	private final TransactionRepository transactionRepository;
	
	public TransactionServiceImpl(TransactionRepository transactionRepository) {
		super();
		this.transactionRepository = transactionRepository;
	}

	@Override
	public ResponseEntity<Transactions> gettransaction(Long id) {
		Optional<Transactions> transaction = transactionRepository.findById(id);
		if(!transaction.isPresent()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(transaction.get(), HttpStatus.OK);
	}

	@Override
	public ResponseEntity<List<Transactions>> gettransactionsByUser(String userId) {
		List<Transactions> transactions = transactionRepository.findAllByUserId(userId);
		if(transactions.isEmpty()) {
			return new ResponseEntity<>(transactions, HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(transactions, HttpStatus.OK);
	}

	@Override
    @Transactional(readOnly = true)
	public List<TransactionResponse> gettransactionByFilters(String userId, TransactionFilterRequest filterRequest) {
	       validateUserId(userId);
	        validateFilters(filterRequest);

	        return transactionRepository.findAll(
	                        TransactionSpecification.withFilters(
	                                userId,
	                                filterRequest
	                        )
	                )
	                .stream()
	                .map(this::mapToResponse)
	                .toList();
	    }

		private void validateUserId(String userId) {

			if (userId == null || userId.isBlank()) {
				throw new IllegalArgumentException("X-User-Id header cannot be blank");
			}
		}

		private void validateFilters(TransactionFilterRequest filterRequest) {

			if (filterRequest == null) {
				return;
			}

			if (filterRequest.fromDate() != null && filterRequest.toDate() != null
					&& filterRequest.fromDate().isAfter(filterRequest.toDate())) {

				throw new IllegalArgumentException("fromDate cannot be after toDate");
			}

			if (filterRequest.minAmount() != null && filterRequest.maxAmount() != null
					&& filterRequest.minAmount().compareTo(filterRequest.maxAmount()) > 0) {

				throw new IllegalArgumentException("minAmount cannot be greater than maxAmount");
			}
		}

		private TransactionResponse mapToResponse(Transactions transaction) {

			Category category = transaction.getCategory();

			return new TransactionResponse(transaction.getId(), transaction.getAccount().getId(),
					category != null ? category.getId() : null, category != null ? category.getName() : null,
					transaction.getExternalTransactionId(), transaction.getMerchantName(), transaction.getDescription(),
					transaction.getAmount(), transaction.getCurrency(), transaction.getTransactionType(),
					transaction.getTransactionStatus(), transaction.getTransactionDate());
		}

}

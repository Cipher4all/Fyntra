package com.tenet.ob.core.accounts.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tenet.ob.core.accounts.entities.Transactions;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions, Long>, JpaSpecificationExecutor<Transactions>{

	List<Transactions> findByAccountId(Long accountId, Pageable pageable);
	
	@Query("SELECT t FROM Transaction t JOIN t.account a WHERE a.userId = :userId")
	List<Transactions> findAllByUserId(@Param("userId") String userId);
	
    Optional<Transactions> findByIdAndAccountUserId(
            Long transactionId,
            String userId
    );
}

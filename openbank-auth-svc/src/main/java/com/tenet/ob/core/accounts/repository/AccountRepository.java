package com.tenet.ob.core.accounts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tenet.ob.core.accounts.entities.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long>{

	List<Account> findByUserId(String userId);

}

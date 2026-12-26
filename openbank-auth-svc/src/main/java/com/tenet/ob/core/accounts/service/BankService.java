package com.tenet.ob.core.accounts.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.tenet.ob.core.accounts.dto.account.BankConnectRequest;
import com.tenet.ob.core.accounts.dto.account.BankConnectionResponse;
import com.tenet.ob.core.accounts.dto.account.BankRequestDTO;
import com.tenet.ob.core.accounts.dto.account.BankResponse;
import com.tenet.ob.core.accounts.dto.account.InstitutionResponse;

public interface BankService {

	ResponseEntity<List<InstitutionResponse>> fetchAllInstitutions();
	ResponseEntity<BankResponse> createBankDetails(BankRequestDTO request);
	ResponseEntity<BankResponse> updateBankDetails(Long institutionId, BankRequestDTO request);
	ResponseEntity<InstitutionResponse> getInstitutionDetails(Long institutionId);
	ResponseEntity<BankConnectionResponse> connectBankAccount(BankConnectRequest request);
}

package com.tenet.ob.core.accounts.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tenet.ob.core.accounts.dto.account.BankConnectRequest;
import com.tenet.ob.core.accounts.dto.account.BankConnectionResponse;
import com.tenet.ob.core.accounts.dto.account.BankRequestDTO;
import com.tenet.ob.core.accounts.dto.account.BankResponse;
import com.tenet.ob.core.accounts.dto.account.InstitutionResponse;
import com.tenet.ob.core.accounts.entities.Institution;
import com.tenet.ob.core.accounts.service.BankService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/v1")
public class BankController {

	private final static Logger logger = LoggerFactory.getLogger(BankController.class);
	
	private final BankService bankService;
	
	public BankController(BankService bankService) {
		super();
		this.bankService = bankService;
	}

	@PostMapping("/banks/connect-bank")
	public ResponseEntity<BankConnectionResponse> connectBank(@Valid @RequestBody BankConnectRequest request){
		return bankService.connectBankAccount(request);
	}
	
	@GetMapping(value = "/banks", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<InstitutionResponse>> getAllInstitutions(){
		return bankService.fetchAllInstitutions();
	}
	
	@PostMapping(value = "/banks", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BankResponse> createBank(@Valid @RequestBody BankRequestDTO request){
		return bankService.createBankDetails(request);
	}
	
	@PutMapping(value = "/banks/{institutionId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BankResponse> updateBankDetails(@PathVariable("institutionId") Long institutionId, @Valid @RequestBody BankRequestDTO request){
		return bankService.updateBankDetails(institutionId, request);
	}
	
	@GetMapping(value = "/banks/{institutionId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<InstitutionResponse> getInstitutionDetails(@PathVariable("institutionId") StrLonging institutionId){
		return bankService.getInstitutionDetails(institutionId);
	}
	
	
}

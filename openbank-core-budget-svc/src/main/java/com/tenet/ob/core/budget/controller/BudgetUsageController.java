package com.tenet.ob.core.budget.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tenet.ob.core.budget.dto.BudgetDTO;
import com.tenet.ob.core.budget.dto.BudgetRequestDTO;
import com.tenet.ob.core.budget.dto.BudgetSummaryResponse;
import com.tenet.ob.core.budget.entities.Budget;
import com.tenet.ob.core.budget.service.BudgetUsageService;

@RestController
@Validated
@CrossOrigin
@RequestMapping("/v1")
public class BudgetUsageController {

	private static final Logger logger = LoggerFactory.getLogger(BudgetUsageController.class);
	
	private final BudgetUsageService budgetUsageService;
	
	public BudgetUsageController(BudgetUsageService budgetUsageService) {
		this.budgetUsageService = budgetUsageService;
	}
	
	@GetMapping(value = "/budgetUsage/{budgetId}/summary", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BudgetSummaryResponse> getBudgetSummary(@PathVariable("budgetId") Long budgetId){
		 return null;
	}
	
	@GetMapping(value = "/budgetUsage/{budgetId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Budget>> getBudgetUsageForSpecificTimeLine(Multiple filters		){
		 return null;
	}
	
	@GetMapping(value = "/budgetUsage/{budgetId}/summary/{categoryId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Budget>> getBudgetByCategory(){
		 return null;
	}
	
	@GetMapping(value = "/budgetUsage/{budgetId}/history", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Budget>> getBudgetHistory(Mulitple filters){
		 return null;
	}
	
	
}

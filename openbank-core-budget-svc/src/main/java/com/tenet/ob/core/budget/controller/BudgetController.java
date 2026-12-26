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
import com.tenet.ob.core.budget.service.BudgetService;

@RestController
@Validated
@CrossOrigin
@RequestMapping("/v1")
public class BudgetController {

	private static final Logger logger = LoggerFactory.getLogger(BudgetController.class);
	
	private final BudgetService budgetService;
	
	public BudgetController(BudgetService budgetService) {
		this.budgetService = budgetService;
	}
	
	@GetMapping(value = "/budgets", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Budget>> getAllBudgets(){
		 return null;
	}
	
	@PostMapping(value = "/budgets/create", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BudgetDTO> createBudget(@RequestBody BudgetRequestDTO request){
		 return null;
	}
	
	@PutMapping(value = "budgets/{budgetId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BudgetDTO> updateBudget(@PathVariable("budgetId") Long budgetId, @RequestBody BudgetDTO budgetDTO){
		return null;
	}
	
	@GetMapping(value = "/budgets/{budgetId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Budget> fetchBudgetbyId(@PathVariable("budgetId") Long budgetId){
		return null;
	}
	
	@DeleteMapping(value = "/budgets/{budgetId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public String deleteBudget(@PathVariable("budgetId") Long budgetId) {
		return null;
	}
	
}

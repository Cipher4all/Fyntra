package com.tenet.ob.core.budget.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tenet.ob.core.budget.entities.Budget;

public class BudgetForecastController {

	@GetMapping(value = "/budgets/{budgetId}/forecast", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Budget> getForecastForBudget(@PathVariable("budgetId") Long budgetId){
		return null;
	}
	
	@GetMapping(value = "/budgets/{budgetId}/categories/{categoryId}/forecast", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Budget> getForecastByCategoryForBudget(@PathVariable("budgetId") Long budgetId){
		return null;
	}
}



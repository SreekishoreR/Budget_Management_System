package com.budget.budgetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.budget.budgetmanagement.entity.Budget;
import com.budget.budgetmanagement.service.BudgetService;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {
	
	@Autowired
	private BudgetService budgetService;
	
	@PostMapping
	public Budget createBudget(@RequestBody Budget budget) {
		return budgetService.createBudget(budget);
	}
	
	@GetMapping("/{id}")
	public Budget getBudget(@PathVariable Long id) {
	    return budgetService.getBudgetById(id);
	}

	
}

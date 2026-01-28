package com.budget.budgetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.budget.budgetmanagement.entity.Expense;
import com.budget.budgetmanagement.service.ExpenseService;


@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

	@Autowired
	private ExpenseService expenseService;
	
	@PostMapping("/{budgetId}")
	public Expense addExpense(
			@PathVariable Long budgetId,
			@RequestBody Expense expense){
		
		return expenseService.addExpense(budgetId, expense);
	}
	
}

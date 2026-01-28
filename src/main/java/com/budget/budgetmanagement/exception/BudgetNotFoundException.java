package com.budget.budgetmanagement.exception;

public class BudgetNotFoundException extends RuntimeException{
	public BudgetNotFoundException(String msg) {
		super(msg);
	}
}

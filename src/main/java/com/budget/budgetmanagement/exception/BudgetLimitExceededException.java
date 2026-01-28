package com.budget.budgetmanagement.exception;

public class BudgetLimitExceededException extends RuntimeException{
	
	public BudgetLimitExceededException(String msg) {
		super(msg);
	}
	
}

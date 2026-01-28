package com.budget.budgetmanagement.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(BudgetNotFoundException.class)
	public ResponseEntity<String> handleBudgetNotFound(BudgetNotFoundException ex)
	{
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(BudgetLimitExceededException.class)
	public ResponseEntity<String> handleBudgetLimitExceeded(BudgetLimitExceededException ex)
	{
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
}

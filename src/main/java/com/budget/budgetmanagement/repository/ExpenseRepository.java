package com.budget.budgetmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.budget.budgetmanagement.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}

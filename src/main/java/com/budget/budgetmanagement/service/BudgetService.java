package com.budget.budgetmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.budget.budgetmanagement.entity.Budget;
import com.budget.budgetmanagement.exception.BudgetNotFoundException;
import com.budget.budgetmanagement.repository.BudgetRepository;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    public Budget createBudget(Budget budget) {
        budget.setUsedAmount(0);
        return budgetRepository.save(budget);
    }

    public Budget getBudgetById(Long id) {
        return budgetRepository.findById(id)
                .orElseThrow(() ->
                        new BudgetNotFoundException("Budget with id " + id + " not found"));
    }
}

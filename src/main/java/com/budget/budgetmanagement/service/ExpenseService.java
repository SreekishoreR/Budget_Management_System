package com.budget.budgetmanagement.service;

import java.time.LocalDate;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.budget.budgetmanagement.entity.Budget;
import com.budget.budgetmanagement.entity.Expense;
import com.budget.budgetmanagement.exception.BudgetNotFoundException;
import com.budget.budgetmanagement.exception.BudgetLimitExceededException;
import com.budget.budgetmanagement.repository.BudgetRepository;
import com.budget.budgetmanagement.repository.ExpenseRepository;

@Service
public class ExpenseService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    private Map<Long, List<Expense>> expenseCache = new HashMap<>();

    public Expense addExpense(Long budgetId, Expense expense) {

        // 1. Fetch Budget
        Optional<Budget> optionalBudget = budgetRepository.findById(budgetId);
        if (optionalBudget.isEmpty()) {
            throw new BudgetNotFoundException(
                "Budget with id: " + budgetId + " not found."
            );
        }

        Budget budget = optionalBudget.get();

        // 2. Overspend validation
        double remainingAmount =
                budget.getTotalAmount() - budget.getUsedAmount();

        if (expense.getAmount() > remainingAmount) {
            throw new BudgetLimitExceededException("Budget Limit Exceeded.");
        }

        // 3. Update budget usage
        budget.setUsedAmount(
                budget.getUsedAmount() + expense.getAmount()
        );
        budgetRepository.save(budget);

        // 4. Prepare expense
        expense.setBudget(budget);
        expense.setExpenseDate(LocalDate.now());

        // 5. Save expense
        Expense savedExpense = expenseRepository.save(expense);

        // 6. Store in collection
        if (!expenseCache.containsKey(budgetId)) {
            expenseCache.put(budgetId, new ArrayList<>());
        }
        expenseCache.get(budgetId).add(savedExpense);

        return savedExpense;
    }

    // ✅ SEPARATE method (outside addExpense)
    public List<Expense> getExpenseFromCache(Long budgetId) {
        return expenseCache.getOrDefault(budgetId, new ArrayList<>());
    }
}

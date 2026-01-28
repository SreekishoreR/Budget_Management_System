package com.budget.budgetmanagement.repository;
import com.budget.budgetmanagement.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, Long>{

}

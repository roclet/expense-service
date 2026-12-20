package za.co.kmc.expensetracker.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import za.co.kmc.expensetracker.entity.*;
import za.co.kmc.expensetracker.repository.*;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseEntryRepository expenseRepository;
    private final ExpensePeriodRepository periodRepository;
    private final ExpenseCategoryRepository categoryRepository;

    public ExpenseService(
            ExpenseEntryRepository expenseRepository,
            ExpensePeriodRepository periodRepository,
            ExpenseCategoryRepository categoryRepository) {

        this.expenseRepository = expenseRepository;
        this.periodRepository = periodRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<ExpenseEntry> getExpenses(Long periodId) {
        return expenseRepository.findByPeriodId(periodId);
    }

    @Transactional
    public ExpenseEntry saveExpense(
            ExpenseEntry expense,
            Long periodId,
            Long categoryId) {

        ExpensePeriod period = periodRepository.findById(periodId)
                .orElseThrow(() ->
                        new RuntimeException("Period not found"));

        ExpenseCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        expense.setPeriod(period);
        expense.setCategory(category);

        return expenseRepository.save(expense);
    }

    @Transactional
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
}
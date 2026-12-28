package kmc.expenseservice.ExpenseCategory;

import java.util.List;

public interface ExpenseCategoryService {
    List<Expense> findAll();
    void CreateExpense( Expense expense);

    Expense getExpenseById(Long id);

    boolean deleteExpenseById(Long id);

    boolean updateExpense(long id, Expense updateExpense);
}

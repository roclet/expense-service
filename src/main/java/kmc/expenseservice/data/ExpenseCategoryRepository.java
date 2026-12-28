package kmc.expenseservice.ExpenseCategory;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseCategoryRepository extends JpaRepository <Expense,Long> {

}

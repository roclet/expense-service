package za.co.kmc.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.kmc.expensetracker.entity.ExpenseCategory;

public interface ExpenseCategoryRepository
        extends JpaRepository<ExpenseCategory, Long> {
}
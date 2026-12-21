package za.co.kmc.expensetracker.repository;

import za.co.kmc.expensetracker.entity.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoryRepository
        extends JpaRepository<ExpenseCategory, Long> {

    List<ExpenseCategory> findAllByOrderBySortOrderAsc();
}
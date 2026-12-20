package za.co.kmc.expensetracker.repository;

import za.co.kmc.expensetracker.entity.PeriodBudget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BudgetRepository
        extends JpaRepository<PeriodBudget, Long> {

    List<PeriodBudget> findByPeriodId(Long periodId);

    Optional<PeriodBudget> findByPeriodIdAndCategoryId(
            Long periodId, Long categoryId
    );
}
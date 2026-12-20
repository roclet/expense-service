package za.co.kmc.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.kmc.expensetracker.entity.PeriodBudget;
import java.util.List;

public interface PeriodBudgetRepository
        extends JpaRepository<PeriodBudget, Long> {

    List<PeriodBudget> findByPeriodId(Long periodId);
}
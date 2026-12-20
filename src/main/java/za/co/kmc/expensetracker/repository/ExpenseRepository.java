package za.co.kmc.expensetracker.repository;

import za.co.kmc.expensetracker.entity.ExpenseEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface ExpenseRepository
        extends JpaRepository<ExpenseEntry, Long> {

    List<ExpenseEntry> findByPeriodId(Long periodId);

    BigDecimal sumByPeriodId(Long periodId);
}


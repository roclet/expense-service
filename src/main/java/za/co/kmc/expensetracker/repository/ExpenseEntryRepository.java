package za.co.kmc.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.kmc.expensetracker.entity.ExpenseEntry;
import java.util.List;

public interface ExpenseEntryRepository
        extends JpaRepository<ExpenseEntry, Long> {

    List<ExpenseEntry> findByPeriodId(Long periodId);
}
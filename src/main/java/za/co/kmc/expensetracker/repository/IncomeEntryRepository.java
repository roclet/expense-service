package za.co.kmc.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.kmc.expensetracker.entity.IncomeEntry;
import java.util.List;

public interface IncomeEntryRepository
        extends JpaRepository<IncomeEntry, Long> {

    List<IncomeEntry> findByPeriodId(Long periodId);
}
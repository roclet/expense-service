package za.co.kmc.expensetracker.repository;

import za.co.kmc.expensetracker.entity.IncomeEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface IncomeRepository
        extends JpaRepository<IncomeEntry, Long> {

    List<IncomeEntry> findByPeriodId(Long periodId);

    @Query("""
        SELECT COALESCE(SUM(i.amount), 0)
        FROM IncomeEntry i
        WHERE i.period.id = :periodId
    """)
    BigDecimal totalByPeriodId(@Param("periodId") Long periodId);
}
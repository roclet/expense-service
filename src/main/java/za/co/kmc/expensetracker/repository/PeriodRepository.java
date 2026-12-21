package za.co.kmc.expensetracker.repository;

import za.co.kmc.expensetracker.entity.ExpensePeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.OffsetDateTime;
import java.util.Optional;

public interface PeriodRepository
        extends JpaRepository<ExpensePeriod, Long> {

    Optional<ExpensePeriod> findByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            OffsetDateTime now1,
            OffsetDateTime now2
    );
}
package za.co.kmc.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.kmc.expensetracker.entity.ExpensePeriod;
import java.time.OffsetDateTime;
import java.util.Optional;

public interface ExpensePeriodRepository
        extends JpaRepository<ExpensePeriod, Long> {

    Optional<ExpensePeriod> findByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            OffsetDateTime now1,
            OffsetDateTime now2
    );
}
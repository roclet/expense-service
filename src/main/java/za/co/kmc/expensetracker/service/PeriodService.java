package za.co.kmc.expensetracker.service;

import za.co.kmc.expensetracker.entity.ExpensePeriod;
import za.co.kmc.expensetracker.repository.PeriodRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@Transactional
public class PeriodService {

    private final PeriodRepository repository;

    public PeriodService(PeriodRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ExpensePeriod> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public ExpensePeriod findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Period not found: " + id));
    }

    @Transactional(readOnly = true)
    public ExpensePeriod findCurrent() {
        OffsetDateTime now = OffsetDateTime.now();

        return repository
                .findByStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        now, now)
                .orElseThrow(() ->
                        new RuntimeException("No current period found"));
    }

    public ExpensePeriod save(ExpensePeriod period) {
        if (period.getEndDate().isBefore(period.getStartDate())) {
            throw new IllegalArgumentException(
                    "End date must be after start date");
        }

        return repository.save(period);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
package za.co.kmc.expensetracker.service;

import za.co.kmc.expensetracker.entity.IncomeEntry;
import za.co.kmc.expensetracker.repository.IncomeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class IncomeService {

    private final IncomeRepository repository;

    public IncomeService(IncomeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<IncomeEntry> findByPeriod(Long periodId) {
        return repository.findByPeriodId(periodId);
    }

    public IncomeEntry save(IncomeEntry income) {
        if (income.getAmount() == null ||
                income.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Income must be greater than zero");
        }

        return repository.save(income);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
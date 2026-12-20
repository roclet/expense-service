package za.co.kmc.expensetracker.service;

import za.co.kmc.expensetracker.entity.PeriodBudget;
import za.co.kmc.expensetracker.repository.BudgetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class BudgetService {

    private final BudgetRepository repository;

    public BudgetService(BudgetRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<PeriodBudget> findByPeriod(Long periodId) {
        return repository.findByPeriodId(periodId);
    }

    public PeriodBudget save(PeriodBudget budget) {
        if (budget.getBudgeted() == null ||
                budget.getBudgeted().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Budget cannot be negative");
        }

        return repository.save(budget);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
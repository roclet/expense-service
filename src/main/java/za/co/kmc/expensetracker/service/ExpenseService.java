package za.co.kmc.expensetracker.service;

import za.co.kmc.expensetracker.entity.ExpenseEntry;
import za.co.kmc.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ExpenseEntry> findByPeriod(Long periodId) {
        return repository.findByPeriodId(periodId);
    }

    public ExpenseEntry save(ExpenseEntry expense) {
        if (expense.getAmount() == null ||
                expense.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero");
        }

        return repository.save(expense);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
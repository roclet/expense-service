package za.co.kmc.expensetracker.service;

import za.co.kmc.expensetracker.entity.ExpenseCategory;
import za.co.kmc.expensetracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ExpenseCategory> findAll() {
        return repository.findAllByOrderBySortOrderAsc();
    }

    public ExpenseCategory save(ExpenseCategory category) {
        return repository.save(category);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
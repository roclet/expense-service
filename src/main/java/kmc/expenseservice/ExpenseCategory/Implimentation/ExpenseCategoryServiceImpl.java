package kmc.expenseservice.ExpenseCategory.Implimentation;

import kmc.expenseservice.ExpenseCategory.Expense;
import kmc.expenseservice.ExpenseCategory.ExpenseCategoryRepository;
import kmc.expenseservice.ExpenseCategory.ExpenseCategoryService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseCategoryServiceImpl implements ExpenseCategoryService {

   // private List<Expense> myCategory = new ArrayList<>();
    ExpenseCategoryRepository   ExpenseCategoryRepository;

    public ExpenseCategoryServiceImpl(ExpenseCategoryRepository expenseCategoryRepository) {
        ExpenseCategoryRepository = expenseCategoryRepository;
    }

    private Long nextId= 1L;
    @Override
    public List<Expense> findAll() {
        return  ExpenseCategoryRepository.findAll();
    }

    @Override
    public void CreateExpense( Expense expense) {
        expense.setId(nextId++);
        ExpenseCategoryRepository.save(expense);
    }

    @Override
    public Expense getExpenseById(Long id) {
       return ExpenseCategoryRepository.findById(id).orElse(null);
    }

    @Override
    public boolean deleteExpenseById(Long id) {
        try {
            ExpenseCategoryRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean updateExpense(long id, Expense updateExpense) {
        Optional<Expense> expenseOptional =  ExpenseCategoryRepository.findById(id);

            if(expenseOptional.isPresent()){
                Expense expense = expenseOptional.get();
                expense.setName(updateExpense.getName());
                expense.setDescription(updateExpense.getDescription());
                expense.setSort_order(updateExpense.getSort_order());
                expense.setInserted_at(updateExpense.getInserted_at());
                expense.setUpdated_at(updateExpense.getUpdated_at());
                return true;
            }

        return false;
    }
}


package kmc.expenseservice.ExpenseCategory.Implimentation;

import kmc.expenseservice.ExpenseCategory.Expense;
import kmc.expenseservice.ExpenseCategory.ExpenseCategoryService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
@Service
public class ExpenseCategoryServiceImpl implements ExpenseCategoryService {

    private List<Expense> myCategory = new ArrayList<>();
private Long nextId= 1L;
    @Override
    public List<Expense> findAll() {
        return myCategory;
    }

    @Override
    public void CreateExpense( Expense expense) {
        expense.setId(nextId++);
          myCategory.add(expense);
    }

    @Override
    public Expense getExpenseById(Long id) {
        for( Expense expense:myCategory){
            if(expense.getId().equals(id)){
                return expense;
            }
        }
        return null;
    }

    @Override
    public boolean deleteExpenseById(Long id) {
        Iterator<Expense> iterator = myCategory.iterator();
        while (iterator.hasNext()) {
            Expense expense = iterator.next();
            if (expense.getId().equals(id)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean updateExpense(long id, Expense updateExpense) {
        for (Expense expense:myCategory){
            if(expense.getId().equals(id)){
                expense.setName(updateExpense.getName());
                expense.setDescription(updateExpense.getDescription());
                expense.setSort_order(updateExpense.getSort_order());
                expense.setInserted_at(updateExpense.getInserted_at());
                expense.setUpdated_at(updateExpense.getUpdated_at());
                return true;
            }
        }
        return false;
    }
}

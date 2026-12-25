package kmc.expenseservice.ExpenseCategory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ExpenseCategoryController {
private ExpenseCategoryService ExpenseCategoryService;

    public ExpenseCategoryController(ExpenseCategoryService expenseCategoryService) {
        ExpenseCategoryService = expenseCategoryService;
    }

    @GetMapping("/myCategory")
public ResponseEntity<List<Expense>> findAll(){
    return ResponseEntity.ok( ExpenseCategoryService .findAll());
}
    @PostMapping("/myCategory")
    public  ResponseEntity<String>  CreateExpense(@RequestBody Expense expense){
        ExpenseCategoryService.CreateExpense(expense);
    return new ResponseEntity<>("Expense category Createed successefully",HttpStatus.OK) ;
    }
@GetMapping("/myCategory/{id}")
public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
    Expense expense = ExpenseCategoryService.getExpenseById(id);

    if(expense!=null)
    return new ResponseEntity<>(expense,HttpStatus.OK);
    return new ResponseEntity<>(expense,HttpStatus.NOT_FOUND);

}
@DeleteMapping("/myCategory/{id}")
public ResponseEntity<String> deleteExpense(@PathVariable Long id){
        boolean deleted = ExpenseCategoryService.deleteExpenseById(id);
        if (deleted)
            return new ResponseEntity<>("Expense Category Deleted Successfully", HttpStatus.OK);
             return new ResponseEntity<>( HttpStatus.NOT_FOUND);
}
@PutMapping("/myCategory/{id}")
public ResponseEntity<String> updateExpense(@PathVariable long id , @RequestBody Expense updateExpense){
        boolean updated= ExpenseCategoryService.updateExpense(id,updateExpense);
        if(updated)
            return new ResponseEntity<>("Expense Category updated successfully",HttpStatus.OK);
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
}



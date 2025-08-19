package com.learning.ExpenseTracker.controller;

import com.learning.ExpenseTracker.model.Expense;
import com.learning.ExpenseTracker.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    //getExpensesByDate
    @GetMapping("/day/{date}")
    public ResponseEntity<List<Expense>> getExpensesByDate(@PathVariable String date){
        List<Expense> expenseList = expenseService.getExpenseByDay(date);
        return new ResponseEntity<>(expenseList, HttpStatus.OK);
    }

    //getExpensesByMonthAndCategory
    @GetMapping("/category/{category}/month")
    public ResponseEntity<List<Expense>> getExpensesByCategoryAndMonth(
            @PathVariable String category,
            @RequestParam String month){
        return ResponseEntity.ok(expenseService.
                getExpenseByCategoryAndMonth(category, month));
    }

    //get expenses by id
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Expense>> getExpenseById(@PathVariable Long id){
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }


    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories(){
        List<String> categories = expenseService.getAllExpenseCategories();

        if(categories.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }

    //add new items
    @PostMapping
    public ResponseEntity<Expense> addNewExpense(@RequestBody Expense expense){
        Expense expenseNew = expenseService.addExpense(expense);
        return new ResponseEntity<>(expenseNew, HttpStatus.CREATED);

    }
    //put mapping
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updatedExpense(@PathVariable Long id, @RequestBody Expense expense){
        expense.setId(id);
        boolean isUpdated = expenseService.updateExpense(expense);
        if(isUpdated){
            return new ResponseEntity<>(expense, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id){
        boolean isDeleted = expenseService.deleteExpense(id);
        if(isDeleted){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

}

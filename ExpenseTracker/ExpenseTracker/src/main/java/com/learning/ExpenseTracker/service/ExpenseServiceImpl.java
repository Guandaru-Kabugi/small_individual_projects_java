package com.learning.ExpenseTracker.service;

import com.learning.ExpenseTracker.model.Expense;
import com.learning.ExpenseTracker.utils.ExpenseDataLoader;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Profile("file")
public class ExpenseServiceImpl implements ExpenseService {

    private static final AtomicLong idCounter = new AtomicLong();

    @Override
    public List<Expense> getExpenseByDay(String date) {
        return ExpenseDataLoader.getExpenseList().
                stream().filter(p -> p.getDate().
                        equalsIgnoreCase(date)).toList();
    }

    @Override
    public List<Expense> getExpenseByCategoryAndMonth(String category, String month) {
        return ExpenseDataLoader.getExpenseList().stream().
                filter(p -> p.getCategory().
                        equalsIgnoreCase(category)
                        && p.getDate().startsWith(month)).toList();
    }

    @Override
    public List<String> getAllExpenseCategories() {
        return ExpenseDataLoader.getExpenseList() //gets all the expenses
                .stream() //this converts the list of expenses into a stream
                // is an abstraction to perform a sequence of operations like filtering mapping etc
                .map(Expense::getCategory) // transforms elements in a stream by applying getcategory to each one of them
                //same as using lambda expense -> expense.getCategory
                .distinct() //remove all duplicates from the categories
                .toList(); //gathers all the categories into a list
    }

    @Override
    public Optional<Expense> getExpenseById(Long id) {
        return ExpenseDataLoader.getExpenseList().stream()
                .filter(expense ->
                        expense.getId().equals(id)).findFirst();
    }

    @Override
    public Expense addExpense(Expense expense) {
        expense.setId(idCounter.incrementAndGet());
        ExpenseDataLoader.getExpenseList().add(expense);
        return expense;
    }

    @Override
    public boolean updateExpense(Expense updatedExpense) {
        Optional<Expense> existingExpense = getExpenseById(updatedExpense.getId());
        if(existingExpense.isPresent()){
            ExpenseDataLoader.getExpenseList().remove(existingExpense.get());
            ExpenseDataLoader.getExpenseList().add(updatedExpense);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteExpense(Long id) {
        Optional<Expense> existingExpense = getExpenseById(id);
        if(existingExpense.isPresent()){
            ExpenseDataLoader.getExpenseList().remove(existingExpense.get());
            return true;
        }

        return false;
    }
}

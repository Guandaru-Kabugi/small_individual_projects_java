package personalexpensetracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import personalexpensetracker.model.Expense;
import personalexpensetracker.utils.ExpenseDataLoader;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class TrackerController {

    //get expenses for a particular day
    //we use the date variable

    //we return a list
    @GetMapping("/expense/day/{date}")
    public List<Expense> getExpenseByDay(
            @PathVariable String date
    ){
        //we use lambda within filter of the stream of expenses
        return ExpenseDataLoader.getExpenses().
                stream().filter(
                        expense -> expense.getDate().
                                equals(date)).collect(Collectors.toList());
    }
    //get expenses for a particular category in a given month
    //we need category and month
    @GetMapping("/expenses/category/{category}/{month}")
    public List<Expense> getExpenseByCategoryMonth(
            @PathVariable String category,
            @RequestParam String month
    ){
        return ExpenseDataLoader.getExpenses().stream().filter(
                expense -> expense.getCategory().equalsIgnoreCase(category)
                && expense.getDate().startsWith(month)
        ).collect(Collectors.toList());
    }

    //get all categories
    @GetMapping("/expenses/category")
    public List<String> getAllExpenseCategories(){
        return ExpenseDataLoader.getExpenses().stream().map(Expense::getCategory)
                .distinct().collect(Collectors.toList());
    }

}

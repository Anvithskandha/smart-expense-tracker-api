package com.hegde.Spring_expense_demo.Controller;

import com.hegde.Spring_expense_demo.Model.Expense;
import com.hegde.Spring_expense_demo.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {
    @Autowired
    private ExpenseService service;

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense){
        return service.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getAll(){
        return service.getAllExpenses();
    }

    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(@PathVariable String category){
        return service.getExpenseByCategory(category);
    }

    @GetMapping("/total")
    public double totalExpense(){
        return service.getTotalExpense();
    }

    @GetMapping("/total/{category}")
    public double totalByCategory(@PathVariable String category){
        return service.getTotalByCategory(category);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.deleteExpense(id);
        return "Expense Deleted";
    }

}

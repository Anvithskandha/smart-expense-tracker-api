package com.hegde.Spring_expense_demo.Service;

import com.hegde.Spring_expense_demo.Model.Expense;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseService {

    private final List<Expense> expenses = new ArrayList<>();

    @PostConstruct
    public void loadData() {
        expenses.addAll(List.of(
                new Expense(1, "Groceries", 2500, "Food", LocalDate.of(2026, 8, 1)),
                new Expense(2, "Petrol", 1800, "Transport", LocalDate.of(2026, 8, 2)),
                new Expense(3, "Movie", 600, "Entertainment", LocalDate.of(2026, 8, 3)),
                new Expense(4, "Electricity Bill", 2200, "Bills", LocalDate.of(2026, 8, 4)),
                new Expense(5, "Restaurant", 1400, "Food", LocalDate.of(2026, 8, 5)),
                new Expense(6, "Bus Pass", 900, "Transport", LocalDate.of(2026, 8, 6)),
                new Expense(7, "Netflix", 649, "Entertainment", LocalDate.of(2026, 8, 7)),
                new Expense(8, "Internet Bill", 999, "Bills", LocalDate.of(2026, 8, 8)),
                new Expense(9, "Coffee", 250, "Food", LocalDate.of(2026, 8, 9)),
                new Expense(10, "Shopping", 3200, "Shopping", LocalDate.of(2026, 8, 10))
        ));
    }

    public Expense addExpense(Expense expense) {
        expenses.add(expense);
        return expense;
    }

    public List<Expense> getAllExpenses() {
        return expenses;
    }

    public List<Expense> getExpenseByCategory(String category) {

        List<Expense> result = new ArrayList<>();

        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category)) {
                result.add(expense);
            }
        }

        return result;
    }

    public double getTotalExpense() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    public double getTotalByCategory(String category) {

        double total = 0;

        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category)) {
                total += expense.getAmount();
            }
        }

        return total;
    }

    public void deleteExpense(int id) {

        expenses.removeIf(expense -> expense.getId() == id);
    }
}

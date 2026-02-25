package com.expensesplitter.service;

import com.expensesplitter.model.Expense;
import com.expensesplitter.model.User;
import com.expensesplitter.strategy.SplitStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExpenseManager {

    private final List<Expense> expenses = new ArrayList<>();
    private final BalanceManager balanceManager;
    private final SplitStrategy splitStrategy;

    public ExpenseManager(SplitStrategy splitStrategy,
                          BalanceManager balanceManager) {
        this.splitStrategy = splitStrategy;
        this.balanceManager = balanceManager;
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);

        Map<User, Double> splits =
                splitStrategy.split(expense.getAmount(),
                                    expense.getParticipants());

        for (User user : splits.keySet()) {
            if (!user.equals(expense.getPaidBy())) {
                balanceManager.updateBalance(user,
                        expense.getPaidBy(),
                        splits.get(user));
            }
        }
    }

    public void showAllExpenses() {
        System.out.println("\nAll Expenses:");
        for (Expense e : expenses) {
            System.out.println(e.getDescription() +
                    " | Amount: " + e.getAmount() +
                    " | Paid by: " + e.getPaidBy());
        }
    }
}
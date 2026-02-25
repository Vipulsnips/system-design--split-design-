package com.expensesplitter.main;

import com.expensesplitter.model.*;
import com.expensesplitter.service.*;
import com.expensesplitter.strategy.*;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        User alice = new User("U1", "Alice");
        User bob = new User("U2", "Bob");
        User charlie = new User("U3", "Charlie");

        BalanceManager balanceManager = new BalanceManager();
        SplitStrategy strategy = new EqualSplitStrategy();
        ExpenseManager expenseManager =
                new ExpenseManager(strategy, balanceManager);

        Expense dinner = new Expense(
                "E1",
                "Dinner",
                900,
                alice,
                Arrays.asList(alice, bob, charlie)
        );

        Expense movie = new Expense(
                "E2",
                "Movie",
                600,
                bob,
                Arrays.asList(alice, bob)
        );

        expenseManager.addExpense(dinner);
        expenseManager.addExpense(movie);

        expenseManager.showAllExpenses();
        balanceManager.showBalances();
    }
}
package com.expensesplitter.service;

import com.expensesplitter.model.User;
import java.util.HashMap;
import java.util.Map;

public class BalanceManager {

    private final Map<User, Map<User, Double>> balances = new HashMap<>();

    public void updateBalance(User from, User to, double amount) {
        balances.putIfAbsent(from, new HashMap<>());
        balances.putIfAbsent(to, new HashMap<>());

        balances.get(from).put(to,
                balances.get(from).getOrDefault(to, 0.0) + amount);
    }

    public void showBalances() {
        System.out.println("\nFinal Balances:");

        for (User u1 : balances.keySet()) {
            for (User u2 : balances.get(u1).keySet()) {

                double amount1 = balances.get(u1).getOrDefault(u2, 0.0);
                double amount2 = balances.getOrDefault(u2, new HashMap<>())
                        .getOrDefault(u1, 0.0);

                if (amount1 > amount2) {
                    System.out.println(u1 + " owes " + u2 + " " + (amount1 - amount2));
                }
            }
        }
    }
}
package com.expensesplitter.strategy;

import com.expensesplitter.model.User;
import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    Map<User, Double> split(double amount, List<User> participants);
}
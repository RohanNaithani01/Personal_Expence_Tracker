package com.ExpenceTracker;

public class Expense {
    String date;
    String category;
    Double amount;
    String description;

    Expense(String date, String category, Double amount, String description) {
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        return date + " | " + category + " | " + amount + " | " + description;
    }

}

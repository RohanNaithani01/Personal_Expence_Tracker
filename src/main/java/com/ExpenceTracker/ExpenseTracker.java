package com.ExpenceTracker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ExpenseTracker {
    static final  String File_Name="expenses.csv";
    static ArrayList<Expense> expenses= new ArrayList<>();

    static void main() {
        loadExpenses();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Expense Tracker ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Report by Category");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addExpense(sc);
                case 2 -> viewExpenses();
                case 3 -> reportByCategory();
                case 4 -> {
                    saveExpenses();
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void saveExpenses() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(File_Name))) {
            for (Expense e : expenses) {
                pw.println(e.date + "," + e.category + "," + e.amount + "," + e.description);
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void reportByCategory() {
        HashMap<String, Double> totals = new HashMap<>();
        for (Expense e : expenses) {
            totals.put(e.category, totals.getOrDefault(e.category, 0.0) + e.amount);
        }
        System.out.println("\n--- Report by Category ---");
        for (String cat : totals.keySet()) {
            System.out.println(cat + " : " + totals.get(cat));
        }
    }

    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    private static void addExpense(Scanner sc) {
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        expenses.add(new Expense(date, category, amount, desc));
        System.out.println("Expense added!");
    }

    private static void loadExpenses() {
        File file = new File(File_Name);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                if (data.length == 4) {
                    expenses.add(new Expense(data[0], data[1], Double.parseDouble(data[2]), data[3]));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}

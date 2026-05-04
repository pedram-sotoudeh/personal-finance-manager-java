package com.finance.app;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;

public class FinanceManager {

    private LinkedList<Transaction> transactions;
    private Map<String, Double> categoryTotals;
    private double budgetLimit;
    private Scanner scanner;

    public FinanceManager() {
        transactions = new LinkedList<>();
        categoryTotals = new HashMap<>();
        budgetLimit = 0.0;
        scanner = new Scanner(System.in);
    }

    public void addTransaction() {
        System.out.print("\nEnter transaction type (income/expense): ");
        String type = scanner.nextLine().trim().toLowerCase();

        while (!type.equals("income") && !type.equals("expense")) {
            System.out.print("Invalid type. Please enter 'income' or 'expense': ");
            type = scanner.nextLine().trim().toLowerCase();
        }

        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();

        double amount = readAmount();
        LocalDate date = LocalDate.now();

        Transaction transaction = new Transaction(type, category, amount, date);
        transactions.add(transaction);

        if (type.equals("expense")) {
            categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + amount);

            if (budgetLimit > 0 && getTotalExpenses() > budgetLimit) {
                System.out.println("Warning: You have exceeded your budget limit.");
            }
        }

        System.out.println("Transaction added successfully.");
    }

    public void viewAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }

        System.out.println("\n--- All Transactions ---");
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }
    }

    public void searchTransactionsByCategory() {
        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }

        System.out.print("\nEnter category to search: ");
        String searchCategory = scanner.nextLine().trim();

        boolean found = false;

        System.out.println("\n--- Search Results ---");
        for (Transaction transaction : transactions) {
            if (transaction.getCategory().equalsIgnoreCase(searchCategory)) {
                System.out.println(transaction);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found for category: " + searchCategory);
        }
    }

    public void deleteTransaction() {
        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }

        viewAllTransactions();
        System.out.print("\nEnter transaction number to delete: ");

        while (true) {
            String input = scanner.nextLine().trim();

            try {
                int index = Integer.parseInt(input);

                if (index >= 1 && index <= transactions.size()) {
                    Transaction removedTransaction = transactions.remove(index - 1);

                    if (removedTransaction.getType().equals("expense")) {
                        updateCategoryTotals();
                    }

                    System.out.println("Transaction deleted successfully.");
                    break;
                } else {
                    System.out.print("Invalid number. Please enter a number between 1 and " + transactions.size() + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }

    public void viewCategorySummary() {
        if (categoryTotals.isEmpty()) {
            System.out.println("\nNo expense categories found.");
            return;
        }

        System.out.println("\n--- Category Summary ---");
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            System.out.println(entry.getKey() + ": " + String.format("%.2f", entry.getValue()) + " USD");
        }
    }

    public void viewFinancialSummary() {
        double totalIncome = 0.0;
        double totalExpense = 0.0;

        for (Transaction transaction : transactions) {
            if (transaction.getType().equals("income")) {
                totalIncome += transaction.getAmount();
            } else if (transaction.getType().equals("expense")) {
                totalExpense += transaction.getAmount();
            }
        }

        double balance = totalIncome - totalExpense;

        System.out.println("\n--- Financial Summary ---");
        System.out.println("Total Income: " + String.format("%.2f", totalIncome) + " USD");
        System.out.println("Total Expenses: " + String.format("%.2f", totalExpense) + " USD");
        System.out.println("Current Balance: " + String.format("%.2f", balance) + " USD");
    }

    public void setBudgetLimit() {
        System.out.print("\nEnter monthly budget limit: ");
        budgetLimit = readAmount();
        System.out.println("Budget limit set to " + String.format("%.2f", budgetLimit) + " USD");
    }

    public void clearAllData() {
        transactions.clear();
        categoryTotals.clear();
        budgetLimit = 0.0;
        System.out.println("\nAll data has been cleared.");
    }

    public void exportToFile() {
        try (FileWriter writer = new FileWriter("finance_report.txt")) {
            writer.write("Personal Finance Report\n");
            writer.write("=======================\n\n");

            for (Transaction transaction : transactions) {
                writer.write(transaction.toString() + "\n");
            }

            writer.write("\nCategory Summary:\n");
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                writer.write(entry.getKey() + ": " + String.format("%.2f", entry.getValue()) + " USD\n");
            }

            writer.write("\nFinancial Summary:\n");
            writer.write("Total Income: " + String.format("%.2f", getTotalIncome()) + " USD\n");
            writer.write("Total Expenses: " + String.format("%.2f", getTotalExpenses()) + " USD\n");
            writer.write("Current Balance: " + String.format("%.2f", (getTotalIncome() - getTotalExpenses())) + " USD\n");

            System.out.println("\nReport exported successfully to finance_report.txt");
        } catch (IOException e) {
            System.out.println("\nAn error occurred while exporting the report.");
        }
    }

    private double readAmount() {
        while (true) {
            System.out.print("Enter amount: ");
            String input = scanner.nextLine().trim();

            try {
                double amount = Double.parseDouble(input);

                if (amount > 0) {
                    return amount;
                } else {
                    System.out.println("Amount must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private void updateCategoryTotals() {
        categoryTotals.clear();

        for (Transaction transaction : transactions) {
            if (transaction.getType().equals("expense")) {
                String category = transaction.getCategory();
                double amount = transaction.getAmount();
                categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + amount);
            }
        }
    }

    private double getTotalIncome() {
        double totalIncome = 0.0;

        for (Transaction transaction : transactions) {
            if (transaction.getType().equals("income")) {
                totalIncome += transaction.getAmount();
            }
        }

        return totalIncome;
    }

    private double getTotalExpenses() {
        double totalExpenses = 0.0;

        for (Transaction transaction : transactions) {
            if (transaction.getType().equals("expense")) {
                totalExpenses += transaction.getAmount();
            }
        }

        return totalExpenses;
    }
}
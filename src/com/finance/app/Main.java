package com.finance.app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        FinanceManager financeManager = new FinanceManager();
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            printMenu();
            choice = readMenuChoice(scanner);

            switch (choice) {
                case 1:
                    financeManager.addTransaction();
                    break;
                case 2:
                    financeManager.viewAllTransactions();
                    break;
                case 3:
                    financeManager.searchTransactionsByCategory();
                    break;
                case 4:
                    financeManager.deleteTransaction();
                    break;
                case 5:
                    financeManager.viewCategorySummary();
                    break;
                case 6:
                    financeManager.viewFinancialSummary();
                    break;
                case 7:
                    financeManager.setBudgetLimit();
                    break;
                case 8:
                    financeManager.clearAllData();
                    break;
                case 9:
                    financeManager.exportToFile();
                    break;
                case 0:
                    System.out.println("\nExiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Personal Finance Manager =====");
        System.out.println("1. Add Transaction");
        System.out.println("2. View All Transactions");
        System.out.println("3. Search Transactions by Category");
        System.out.println("4. Delete Transaction");
        System.out.println("5. View Category Summary");
        System.out.println("6. View Financial Summary");
        System.out.println("7. Set Budget Limit");
        System.out.println("8. Clear All Data");
        System.out.println("9. Export to File");
        System.out.println("0. Exit");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print("Choose an option: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 0 && choice <= 9) {
                    return choice;
                } else {
                    System.out.println("Please enter a number between 0 and 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only.");
            }
        }
    }
}
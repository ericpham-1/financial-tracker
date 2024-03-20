package core;

import core.objects.Expenses;
import core.objects.Income;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * CPSC 233 W24 Group Project core.Menu.java
 * core.Menu for the Finance Tracker
 * @author Eric Pham, May Liu, Sam Bergeron Belton
 * @email eric.pham1@ucalgary.ca, may.liu1@ucalgary.ca, sam.bergeronbelton@ucalgary.ca
 * @version 1.0
 */

/**
 * Menu for the Finance Tracker, adapted to support an object-oriented approach with a focus on transactions.
 */
public class Menu {
    // Scanner for user input
    private static final Scanner scanner = new Scanner(System.in);
    // ArrayList of menu options
    private static final ArrayList<String> options = new ArrayList<>();
    static {
        options.add("Exit");
        options.add("Add Transaction");
        options.add("View Transactions");
        options.add("View Current Balance");
        options.add("View Average Spending by Category");
        options.add("View Total Spending Breakdown");
        options.add("View Account Summary");
        options.add("Analyze Account");
    }

    // Message at the beginning of the menu
    private static String optMessage = buildMenuOptionsMessage();

    // Helper method to build the initial menu options message
    private static String buildMenuOptionsMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append("Finance Tracker Menu\n");
        for (int i = 0; i < options.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, options.get(i)));
        }
        return sb.toString();
    }

    public static void menuLoop() {
        while (true) {
            System.out.println(optMessage);
            System.out.print("Select an option: ");
            int option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 0 -> {
                    System.out.println("Exiting... Thank you for using Finance Tracker.");
                    return;
                }
                case 1 -> addTransaction();
                case 2 -> viewTransactions();
                case 3 -> menuCurrentBalance();
                case 4 -> menuAverageSpendingByCategory();
                case 5 -> menuSpendingBreakdown();
                case 6 -> menuViewAccountSummary();
                case 7 -> menuAccountAnalysis();
                default -> System.out.println("Invalid option, please choose again.");
            }
        }
    }

    private static void addTransaction() {
        // Implementation for adding a transaction
    }

    private static void viewTransactions() {
        // Implementation for viewing transactions
    }

    // Implement the placeholders for these methods based on your new system's capabilities
    private static void menuCurrentBalance() {
        // Placeholder implementation
    }

    private static void menuAverageSpendingByCategory() {
        // Placeholder implementation
    }

    private static void menuSpendingBreakdown() {
        // Placeholder implementation
    }

    private static void menuViewAccountSummary() {
        // Placeholder implementation
    }

    private static void menuAccountAnalysis() {
        // Placeholder implementation
    }

    public static void main(String[] args) {
        menuLoop();
    }
}

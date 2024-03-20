package core;

import core.objects.Expenses;
import core.objects.Income;
import core.objects.Transaction;

import java.util.ArrayList;
import java.util.HashSet;

import java.util.HashMap;
import java.time.LocalDateTime;
/**
 * CPSC 233 W24 Group Project core.Data.java
 * core.Data storage for the Finance Tracker
 * @author Eric Pham, May Liu, Sam Bergeron Belton
 * @email eric.pham1@ucalgary.ca, may.liu1@ucalgary.ca, sam.bergeronbelton@ucalgary.ca
 * @version 1.0
 */

public class Data {

    /**
     * Hashmaps to store user expenses and incomes
     * expenses and incomes entries are linked with time
     */
    public static final HashMap<String, ArrayList<Expenses>> expenses = new HashMap<>();
    public static final HashMap<String, ArrayList<Income>> incomes = new HashMap<>();
    private static final HashSet<String> emails = new HashSet<>();

    /**
     * Hashset to store emails
     * ensures each email is unique
     */

    /**
     * Stores expense information from the user
     * @param name name of the user
     * @param email email address of the user
     * @param foodExpenses the amount of expenses for the food category
     * @param rentExpenses the amount of expenses for the rent category
     * @param entertainmentExpenses the amount of expenses for the entertainment category
     * @param transportationExpenses the amount of expenses for the transportation category
     * @param otherExpenses the amount of expenses for the other category
     * @return returns false if the storage was successful
     */
    public static boolean storeExpenses(LocalDateTime date, String name, String email, double amount, String category, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses) {
        // Add email to the set of unique emails
        emails.add(email);

        Expenses expenses = new Expenses(date, name, email, amount, category, foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses);

        // Check if the email already exists in the expenses map
        if (Data.expenses.containsKey(email)) {
            // Update existing expenses entry for the email
            Data.expenses.get(email).add(expenses);
        } else {
            // Otherwise, create a new entry for the email in the expenses map
            ArrayList<Expenses> expensesEmailEntry = new ArrayList<>();
            expensesEmailEntry.add(expenses);
            Data.expenses.put(email, expensesEmailEntry);
        }
        return true;
    }

    /**
     * Stores income info for the user
     * If the user email already exists, the income entry is updated
     *
     * @param name         name associated with the income entry
     * @param email        email address
     * @param amount total income amount
     * @return false
     */
    public static boolean storeIncome(LocalDateTime date, String name, String email, double amount) {
        // Add email to the set of unique emails
        emails.add(email);

        Income income = new Income(date, name, email, amount);

        // Check if the email already exists in the incomes map
        if (incomes.containsKey(email)) {
            // Update existing incomes entry
            incomes.get(email).add(income);
        } else {
            // Create a new entry for the email in the incomes map
            ArrayList<Income> incomeEmailEntry = new ArrayList<>();
            incomeEmailEntry.add(income);
            incomes.put(email, incomeEmailEntry);
        }
        return false;
    }

    /**
     * Calculates the total expenses for each specific category and email
     * @param email core.objects.User's email address
     * @param category The expense category
     * @return The total expenses for the specified category and associated email
     */
    public static double calculateSpendingBreakdown(String email, String category) {
        double totalExpense = 0;

        // Check if the email is associated with expenses
        if (expenses.containsKey(email)) {
            for (Expenses expense: expenses.get(email)) {
                // Switch statements to handle the different category options
                switch (category) {
                    case "FOOD":
                        totalExpense += expense.getFoodExpenses();
                        break;
                    case "RENT":
                        totalExpense += expense.getRentExpenses();
                        break;
                    case "ENTERTAINMENT":
                        totalExpense += expense.getEntertainmentExpenses();
                        break;
                    case "TRANSPORTATION":
                        totalExpense += expense.getTransportationExpenses();
                        break;
                    case "OTHER":
                        totalExpense += expense.getOtherExpenses();
                        break;
                    default:
                        System.out.printf("core.objects.Category %s not recognized%n", category);
                }
            }
        }
        return totalExpense;
    }
}

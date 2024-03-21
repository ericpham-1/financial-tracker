package core;

import core.objects.Expenses;
import core.objects.Income;

import java.util.ArrayList;
import java.util.HashSet;

import java.util.HashMap;

/**
 * CPSC 233 W24 Group Project core.Data.java
 * core.Data storage for the Finance Tracker
 *
 * @author Eric Pham, May Liu, Sam Bergeron Belton
 * @version 1.0
 * @email eric.pham1@ucalgary.ca, may.liu1@ucalgary.ca, sam.bergeronbelton@ucalgary.ca
 */

public class Data {

    /**
     * Hashmaps to store user expenses and incomes
     * expenses and incomes entries are linked with time
     */
    private final HashMap<String, ArrayList<Expenses>> expenses;
    private final HashMap<String, ArrayList<Income>> incomes;
    private final HashSet<String> emails;

    public Data() {
        expenses = new HashMap<>();
        incomes = new HashMap<>();
        emails = new HashSet<>();
    }

    /**
     * Stores expense information from the user
     * @param expense The expenses by category
     * @return returns false if the storage was successful
     */
    public boolean storeExpenses(Expenses expense) {
        // Add email to the set of unique emails
        String email = expense.getEmail();
        emails.add(email);

        // Get the list of expenses for the email that the user inputs
        ArrayList<Expenses> expensesList = expenses.getOrDefault(email, new ArrayList<>());

        // Iterates over expensesList
        for (Expenses existingExpense : expensesList) {
            // If an Expense object in the list matches the details of the new Expense object, it will return true in that they are equal
            if (existingExpense.equals(expense)) {
                // Updates the expense if there's a match
                expensesList.set(expensesList.indexOf(existingExpense), expense);
                return true;
            }
        }

        // If no expenses are found, then add the new expense to the list
        expensesList.add(expense);
        expenses.put(email, expensesList);
        return false;
    }

    /**
     * Stores income info for the user
     * If the user email already exists, the income entry is updated
     *
     * @param income The income that the user inputs
     */
    public boolean storeIncome(Income income) {
        // Add email to the set of unique emails
        String email = income.getEmail();
        emails.add(email);

        ArrayList<Income> incomeList = this.incomes.getOrDefault(email, new ArrayList<>());

        for (Income existingIncome : incomeList) {
            if (existingIncome.equals(income)) {
                // Found a matching income
                return true;
            }
        }

        incomeList.add(income);
        incomes.put(email, incomeList);
        return false;
    }

    public HashMap<String, ArrayList<Expenses>> getExpenses() {
        return expenses;
    }

    public HashMap<String, ArrayList<Income>> getIncomes() {
        return incomes;
    }
}

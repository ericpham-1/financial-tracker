import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.time.LocalDateTime;
/**
 * CPSC 233 W24 Group Project Data.java
 * Data storage for the Finance Tracker
 * @author Eric Pham, May Liu, Sam Bergeron Belton
 * @email eric.pham1@ucalgary.ca, may.liu1@ucalgary.ca, sam.bergeronbelton@ucalgary.ca
 * @version 1.0
 */

public class Data {

    /**
     * Hashmaps to store user expenses and incomes
     * expenses and incomes entries are linked with time
     */
    public static final HashMap<String, ArrayList<ExpensesList>> expenses = new HashMap<>();
    public static final HashMap<String, ArrayList<Object[]>> incomes = new HashMap<>();
    private static final HashSet<String> emails = new HashSet<>();

    /**
     * Hashset to store emails
     * ensures each email is unique
     */

    // Variables for income indices
    public static final int INDEX_NAME_INCOME = 0;
    public static final int INDEX_EMAIL_INCOME = 1;
    public static final int INDEX_INCOME_AMOUNT = 2;
    public static final int INDEX_INCOME_TIMESTAMP = 3;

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
    public static boolean storeExpenses(String name, String email, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses) {
        // Add email to the set of unique emails
        emails.add(email);

        ExpensesList expensesList = new ExpensesList(name, email, foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses, LocalDateTime.now());

        // Check if the email already exists in the expenses map
        if (expenses.containsKey(email)) {
            // Update existing expenses entry for the email
            expenses.get(email).add(expensesList);
        } else {
            // Otherwise, create a new entry for the email in the expenses map
            ArrayList<ExpensesList> expensesListArrayList = new ArrayList<>();
            expensesListArrayList.add(expensesList);
            expenses.put(email, expensesListArrayList);
        }
        return true;
    }

    /**
     * Stores income info for the user
     * If the user email already exists, the income entry is updated
     *
     * @param name         name associated with the income entry
     * @param email        email address
     * @param incomeAmount total income amount
     * @return false
     */
    public static boolean storeIncome(String name, String email, double incomeAmount) {
        // Add email to the set of unique emails
        emails.add(email);

        // Create an income array
        Object[] income = new Object[4];
        income[INDEX_NAME_INCOME] = name;
        income[INDEX_EMAIL_INCOME] = email;
        income[INDEX_INCOME_AMOUNT] = incomeAmount;
        income[INDEX_INCOME_TIMESTAMP] = LocalDateTime.now();

        // Check if the email already exists in the incomes map
        if (incomes.containsKey(email)) {
            // Update existing incomes entry
            incomes.get(email).add(income);
        } else {
            // Create a new entry for the email in the incomes map
            ArrayList<Object[]> incomeList = new ArrayList<>();
            incomeList.add(income);
            incomes.put(email, incomeList);
        }
        return false;
    }

    /**
     * Calculates the total expenses for each specific category and email
     * @param email User's email address
     * @param category The expense category
     * @return The total expenses for the specified category and associated email
     */
    public static double calculateSpendingBreakdown(String email, String category) {
        double totalExpense = 0;

        // Check if the email is associated with expenses
        if (expenses.containsKey(email)) {
            for (ExpensesList expense: expenses.get(email)) {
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
                        System.out.printf("Category %s not recognized%n", category);
                }
            }
        }
        return totalExpense;
    }
}

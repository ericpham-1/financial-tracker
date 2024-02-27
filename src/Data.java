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
    public static void clear() {
    }

    /**
     * Hashmaps to store user expenses and incomes
     * expenses and incomes entries are linked with time
     */
    public static final HashMap<String, ArrayList<Object[]>> expenses = new HashMap<>();
    public static final HashMap<String, ArrayList<Object[]>> incomes = new HashMap<>();

    /**
     * Hashset to store emails
     * ensures each email is unique
     */
    private static final HashSet<String> emails = new HashSet<>();

    // Variables for expense indices (constants with no meaning/assigned value)
    public static final int INDEX_NAME = 0;
    public static final int INDEX_EMAIL = 1;
    public static final int INDEX_FOOD = 2;
    public static final int INDEX_RENT = 3;
    public static final int INDEX_ENTERTAINMENT = 4;
    public static final int INDEX_TRANSPORTATION = 5;
    public static final int INDEX_OTHER = 6;
    public static final int INDEX_EXPENSE_TIMESTAMP = 7;
    public static final int INDEX_TOTAL_INCOME = 8;
    public static final int INDEX_TOTAL_EXPENSE = 9;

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

        // Create an expense array
        Object[] expense = new Object[10];
        expense[INDEX_NAME] = name;
        expense[INDEX_EMAIL] = email;
        expense[INDEX_FOOD] = foodExpenses;
        expense[INDEX_RENT] = rentExpenses;
        expense[INDEX_ENTERTAINMENT] = entertainmentExpenses;
        expense[INDEX_TRANSPORTATION] = transportationExpenses;
        expense[INDEX_OTHER] = otherExpenses;
        expense[INDEX_EXPENSE_TIMESTAMP] = LocalDateTime.now();
        expense[INDEX_TOTAL_INCOME] = otherExpenses;
        expense[INDEX_TOTAL_EXPENSE] = otherExpenses;

        // Check if the email already exists in the expenses map
        if (expenses.containsKey(email)) {
            // Update existing expenses entry
            expenses.get(email).add(expense);

        } else {
            // Create a new entry for the email in the expenses map
            ArrayList<Object[]> expensesList = new ArrayList<>();
            expensesList.add(expense);
            expenses.put(email, expensesList);
        }
        return false;
    }

    /**
     * Stores income info for the user
     * If the user email already exists, the income entry is updated
     *
     * @param name         name associated with the income entry
     * @param email        email address
     * @param incomeAmount total income amount
     * @return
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
            for (Object[] expense: expenses.get(email)) {
                // Switch statements to handle the different category options
                switch (category) {
                    case "FOOD":
                        totalExpense += (double) expense[INDEX_FOOD];
                        break;
                    case "RENT":
                        totalExpense += (double) expense[INDEX_RENT];
                        break;
                    case "ENTERTAINMENT":
                        totalExpense += (double) expense[INDEX_ENTERTAINMENT];
                        break;
                    case "TRANSPORTATION":
                        totalExpense += (double) expense[INDEX_TRANSPORTATION];
                        break;
                    case "OTHER":
                        totalExpense += (double) expense[INDEX_OTHER];
                        break;
                    default:
                        System.out.printf("Category %d not recognized%n", category);
                }
            }
        }
        return totalExpense;
    }
}

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.time.LocalDateTime;

public class Data {
    // creating an empty arraylist
    public static final HashMap<String, ArrayList<Object[]>> expenses = new HashMap<>();
    public static final HashMap<String, ArrayList<Object[]>> incomes = new HashMap<>();

    // hashset for duplicate email checking
    private static final HashSet<String> emails = new HashSet<>();

    // Variables for expense indices (constants with no meaning/assigned value)
    public static final int INDEX_NAME = 0;
    public static final int INDEX_EMAIL = 1;
    public static final int INDEX_FOOD = 2;
    public static final int INDEX_RENT = 3;
    public static final int INDEX_ENTERTAINMENT = 4;
    public static final int INDEX_TRANSPORTATION = 5;
    public static final int INDEX_OTHER = 6;
    public static final int INDEX_WITHDRAW = 7;
    public static final int INDEX_EXPENSE_TIMESTAMP = 8;

    public static boolean storeExpenses(String name, String email, int foodExpenses, int rentExpenses, int entertainmentExpenses, int transportationExpenses, int otherExpenses) {
        // Add email to the set of unique emails
        emails.add(email);

        // Create an expense array
        Object[] expense = new Object[9];
        expense[INDEX_NAME] = name;
        expense[INDEX_EMAIL] = email;
        expense[INDEX_FOOD] = foodExpenses;
        expense[INDEX_RENT] = rentExpenses;
        expense[INDEX_ENTERTAINMENT] = entertainmentExpenses;
        expense[INDEX_TRANSPORTATION] = transportationExpenses;
        expense[INDEX_OTHER] = otherExpenses;
        expense[INDEX_WITHDRAW] = false;
        expense[INDEX_EXPENSE_TIMESTAMP] = LocalDateTime.now();

        // Check if the email already exists in the expenses map
        if (expenses.containsKey(email)) {
            // Update existing expenses entry
            expenses.get(email).add(expense);
            // DEBUG THING PRINT MECHANISM LOL
            System.out.println(expenses);
            for (String emailLol : expenses.keySet()) {
                System.out.println("Email: " + email);
                for (Object[] expenseLol : expenses.get(emailLol)) {
                    System.out.println("Expense:");
                    System.out.println("\tName: " + expense[Data.INDEX_NAME]);
                    System.out.println("\tEmail: " + expense[Data.INDEX_EMAIL]);
                    System.out.println("\tFood Expenses: " + expense[Data.INDEX_FOOD]);
                    System.out.println("\tRent Expenses: " + expense[Data.INDEX_RENT]);
                    System.out.println("\tEntertainment Expenses: " + expense[Data.INDEX_ENTERTAINMENT]);
                    System.out.println("\tTransportation Expenses: " + expense[Data.INDEX_TRANSPORTATION]);
                    System.out.println("\tOther Expenses: " + expense[Data.INDEX_OTHER]);
                    System.out.println("\tWithdraw: " + expense[Data.INDEX_WITHDRAW]);
                    System.out.println("\tTimestamp: " + expense[Data.INDEX_EXPENSE_TIMESTAMP]);
                }
            }

        } else {
            // Create a new entry for the email in the expenses map
            ArrayList<Object[]> expensesList = new ArrayList<>();
            expensesList.add(expense);
            expenses.put(email, expensesList);
        }
        return false;
    }

    // to check for duplicate emails
    private static boolean checkExistEmails(String email) {
        boolean result = emails.contains(email);
        // adding the email to the email list if it's not contained in the set already
        if (!result) {
            emails.add(email);
        }
        return result;
    }

    // Variables for income indices
    public static final int INDEX_NAME_INCOME = 0;
    public static final int INDEX_EMAIL_INCOME = 1;
    public static final int INDEX_INCOME_AMOUNT = 2;
    public static final int INDEX_INCOME_TIMESTAMP = 3;

    public static void storeIncome(String name, String email, int incomeAmount) {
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
    }

    public static HashMap<String, ArrayList<Object[]>> getAccountSummary () {
        return expenses;
    }
}

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.time.LocalDateTime;

public class Data {
    // creating an empty arraylist
    private static final ArrayList<Object[]> expenses = new ArrayList<>();
    private static final ArrayList<Object[]> incomes = new ArrayList<>();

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
        // Checking if expenses are stored in the email given by the user
        if (checkExistEmails(email)) {
            Object[] expense = new Object[8];
            expense[INDEX_NAME] = name;
            expense[INDEX_EMAIL] = email;
            expense[INDEX_FOOD] = foodExpenses;
            expense[INDEX_RENT] = rentExpenses;
            expense[INDEX_ENTERTAINMENT] = entertainmentExpenses;
            expense[INDEX_TRANSPORTATION] = transportationExpenses;
            expense[INDEX_OTHER] = otherExpenses;
            expense[INDEX_WITHDRAW] = false;
            expenses.add(expense);
            return true;
        } else {
            return false;
        }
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
        // Store the income
        Object[] income = new Object[3];
        income[INDEX_NAME] = name;
        income[INDEX_EMAIL] = email;
        income[INDEX_INCOME_AMOUNT] = incomeAmount;
        incomes.add(income);
    }

}

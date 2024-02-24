import java.util.ArrayList;
import java.util.Objects;

public class Data {
    // empty arraylist
    private static final ArrayList<Object[]> expenses = new ArrayList<>();

    // No magic numbers >:(
    public static final int INDEX_NAME = 0;
    public static final int INDEX_FOOD = 1;
    public static final int INDEX_RENT = 2;
    public static final int INDEX_ENTERTAINMENT = 3;
    public static final int INDEX_TRANSPORTATION = 4;
    public static final int INDEX_OTHER = 5;
    public static final int INDEX_WITHDRAWN = 6;

    public static boolean storeExpenses(String name, int foodExpenses, int rentExpenses, int entertainmentExpenses, int transportationExpenses, int otherExpenses) {
    // returning true for now so the code runs
        // check if storage is already there (need to work on which one's to check)
        if (!checkExistsExpense(name)) {
            Object[] expense = new Object[7];
            expense[0] = name;
            expense[1] = foodExpenses;
            expense[2] = rentExpenses;
            expense[3] = entertainmentExpenses;
            expense[4] = transportationExpenses;
            expense[5] = otherExpenses;
            expense[6] = false;
            System.out.println("Stored");
            expenses.add(expense);
            return true;
        } else {
            return  false;
        }
    }

    private static boolean checkExistsExpense(String name) { // need more parameters
        for(Object[] expense: expenses) {
            if (expense[INDEX_NAME].equals(name)) {// can add more parameters here
            return true;
            }
        }
        return false;
    }
}

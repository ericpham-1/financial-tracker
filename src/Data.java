import java.util.ArrayList;
import java.util.Objects;

public class Data {
    // empty arraylist
    private static final ArrayList<Object[]> expenses = new ArrayList<>();
    public static boolean storeExpenses(String name, int foodExpenses, int rentExpenses, int entertainmentExpenses, int transportationExpenses, int otherExpenses) {
    // returning true for now so the code runs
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
    }
}

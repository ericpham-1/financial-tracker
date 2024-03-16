import java.time.LocalDateTime;

public class ExpensesList {
    public static final int INDEX_EXPENSE_TIMESTAMP = 7;

    private String name, email;
    private int foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses;
    private LocalDateTime timestamp;

    public ExpensesList(String name, String email, int foodExpenses, int rentExpenses, int entertainmentExpenses, int transportationExpenses, int otherExpenses, LocalDateTime timestamp) {
        this.name = name;
        this.email = email;
        this.foodExpenses = foodExpenses;
        this.rentExpenses = rentExpenses;
        this.entertainmentExpenses = entertainmentExpenses;
        this.transportationExpenses = transportationExpenses;
        this.otherExpenses = otherExpenses;
        this.timestamp = timestamp;
    }
}

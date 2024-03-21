package core.objects;

/**
 * Abstract class to represent a financial transaction in the finance tracker system.
 * This class will be extended by specific types of transactions such as Income and Expense.
 */
public abstract class Transaction {
    private String name;
    private String email;

    /**
     * Constructor for a Transaction object.
     *
     */
    public Transaction(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}

package core.objects;

import java.time.LocalDateTime;

/**
 * Abstract class to represent a financial transaction in the finance tracker system.
 * This class will be extended by specific types of transactions such as Income and Expense.
 */
public abstract class Transaction {
    private LocalDateTime date;
    private String name;
    private String email;
    private double amount;
    private String category;

    /**
     * Constructor for a Transaction object.
     *
     * @param date   the date and time of the transaction
     * @param amount the monetary amount of the transaction
     */
    public Transaction(LocalDateTime date, String name, String email, double amount) {
        this.date = date;
        this.name = name;
        this.email = email;
        this.amount = amount;
        this.category = category;
    }

    // Getters

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    protected LocalDateTime getDate() {
        return date;
    }

    protected double getAmount() {
        return amount;
    }

    protected String getCategory() {
        return category;
    }

    // Setters
    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Abstract method to get detailed information about the transaction.
     * This method must be implemented by subclasses to return a string representation of the transaction.
     *
     * @return a string containing details of the transaction.
     */
}

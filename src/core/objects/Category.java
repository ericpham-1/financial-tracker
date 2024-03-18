package core.objects;

import java.util.ArrayList;

public class Category {
    private String name;
    private ArrayList<Transaction> transactions;

    public Category(String name) {
        this.name = name;
        this.transactions = new ArrayList<>();
    }

    // Add transaction to the category
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    // Calculate total amount of transactions for this category
    public double getTotalAmount() {
        double totalAmount = 0;
        for (Transaction transaction : transactions) {
            totalAmount += transaction.getAmount();
        }
        return totalAmount;
    }
}
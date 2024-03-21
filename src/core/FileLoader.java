package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class FileLoader {
    public static Data load(File file) {
        Data data = new Data();
        try (Scanner scanner = new Scanner(file)) {
            String line = scanner.nextLine();
            if (line.equals("Accounts")) {
                return null;
            }
            boolean found_transactions = false;
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                if (line.equals("Transactions")) {
                    found_transactions = true;
                    break;
                }
                String[] parts = line.split(",");
                String name = parts[0];
                String email = parts[1];
                data.storeNewAccount(name, email);
            }
            if (!found_transactions) {
                System.out.println("Transactions not found!");
                return null;
            }
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 3) { // Expense
                    String date = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String category = parts[2];
                    data.storeNewExpense(date, amount, category);
                } else if (parts.length == 2) { // Income
                    String date = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    data.storeNewIncome(date, amount);
                } else {
                    System.out.println("Invalid transaction details!");
                    return null;
                }
            }
        } catch (IOException ioe) {
            return null;
        }
        return data;
    }
}
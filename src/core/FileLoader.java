package core;

import java.io.File;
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
                data.storeNewEmail(name, email);
            }
            if (!found_transactions) {
                System.out.println("Transactions not found!");
                return null;
            }
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 7) { // Expense
                    String name = parts[0];
                    String email = parts[1];
                    double foodExpenses = Double.parseDouble(parts[2]);
                    double rentExpenses = Double.parseDouble(parts[3]);
                    double entertainmentExpenses = Double.parseDouble(parts[4]);
                    double transportationExpenses = Double.parseDouble(parts[5]);
                    double otherExpenses = Double.parseDouble(parts[6]);
                    Data.storeExpenses(name, email, foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses);
                } else if (parts.length == 3) { // Income
                    String name = parts[0];
                    String email = parts[1];
                    double incomeAmount = Double.parseDouble(parts[2]);
                    Data.storeIncome(name, email, incomeAmount);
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

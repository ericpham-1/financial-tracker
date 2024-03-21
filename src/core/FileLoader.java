package core;

import core.objects.Data;
import core.objects.Expenses;
import core.objects.Income;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileLoader {
    public static Data load(File file) {
        Data data = new Data();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // Assuming first line or other lines might be headers or empty, skip them
                if (line.trim().isEmpty() || line.startsWith("Transactions")) continue;

                String[] parts = line.split(",");
                if (parts.length == 7) { // Assuming Expenses
                    // Parsing values
                    String name = parts[0];
                    String email = parts[1];
                    double foodExpenses = Double.parseDouble(parts[2]);
                    double rentExpenses = Double.parseDouble(parts[3]);
                    double entertainmentExpenses = Double.parseDouble(parts[4]);
                    double transportationExpenses = Double.parseDouble(parts[5]);
                    double otherExpenses = Double.parseDouble(parts[6]);
                    // Create Expenses object and store it
                    Expenses expense = new Expenses(name, email, foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses);
                    data.storeTransaction(expense);
                } else if (parts.length == 4) { // Assuming Income with name, email, and income amount
                    String name = parts[0];
                    String email = parts[1];
                    double incomeAmount = Double.parseDouble(parts[2]);
                    // Create Income object and store it
                    Income income = new Income(name, email, incomeAmount);
                    data.storeTransaction(income);
                } else {
                    System.err.println("Invalid transaction format.");
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to load data: " + e.getMessage());
            return null;
        }
        return data;
    }
}

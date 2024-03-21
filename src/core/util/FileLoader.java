package core.util;

import core.Data;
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
                String[] parts = line.split(",");
                if (parts.length == 7) { // Assuming Expense
                    // Construct an Expenses object
                    Expenses expense = new Expenses(
                            parts[0], // name
                            parts[1], // email
                            Double.parseDouble(parts[2]), // foodExpenses
                            Double.parseDouble(parts[3]), // rentExpenses
                            Double.parseDouble(parts[4]), // entertainmentExpenses
                            Double.parseDouble(parts[5]), // transportationExpenses
                            Double.parseDouble(parts[6])  // otherExpenses
                    );
                    data.storeExpenses(expense);
                } else if (parts.length == 3) { // Assuming Income
                    Income income = new Income(
                            parts[0], // name
                            parts[1], // email
                            Double.parseDouble(parts[2]) // incomeAmount
                    );
                    data.storeIncome(income);
                } else {
                    System.err.println("Invalid line format: " + line);
                }
            }
        } catch (IOException ioe) {
            return null;
        }
        return data;
    }
}
package core;

import core.objects.Data;
import core.objects.Expenses;
import core.objects.Income;
import core.objects.Transaction;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {
    public static boolean save(File file, Data data) {
        try (FileWriter fw = new FileWriter(file)) {
            for (Transaction transaction : data.getAllTransactions()) {
                if (transaction instanceof Expenses expense) {
                    fw.write(String.format("%s, %s, %f, %f, %f, %f, %f%n", expense.getName(), expense.getEmail(),
                            expense.getFoodExpenses(), expense.getRentExpenses(), expense.getEntertainmentExpenses(),
                            expense.getTransportationExpenses(), expense.getOtherExpenses()));
                } else if (transaction instanceof Income income) {
                    fw.write(String.format("%s, %s, %f%n", income.getName(), income.getEmail(), income.getIncomeAmount()));
                }
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
            return false;
        }
        return true;
    }
}
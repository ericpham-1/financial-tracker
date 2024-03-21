package core.util;

import core.Data;
import core.objects.Expenses;
import core.objects.Income;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileSaver {
    public static boolean save(File file, Data data) {
        try (FileWriter fw = new FileWriter(file)) {
            for (ArrayList<Expenses> expensesList : data.getExpenses().values()) {
                for (Expenses expense : expensesList) {
                    fw.write(String.format("%s,%s,%.2f,%.2f,%.2f,%.2f,%.2f%n",
                            expense.getName(), expense.getEmail(), expense.getFoodExpenses(),
                            expense.getRentExpenses(), expense.getEntertainmentExpenses(),
                            expense.getTransportationExpenses(), expense.getOtherExpenses()));
                }
            }
            for (ArrayList<Income> incomesList : data.getIncomes().values()) {
                for (Income income : incomesList) {
                    fw.write(String.format("%s,%s,%.2f%n",
                            income.getName(), income.getEmail(), income.getIncomeAmount()));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}
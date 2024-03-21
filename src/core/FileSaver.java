package core;

import core.objects.Expenses;
import core.objects.Income;
import core.objects.Transaction;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {
    public static boolean save(File file, Data data) throws IOException {
        try(FileWriter fw = new FileWriter(file)) {
            fw.write("Accounts\n");
            for (Transaction account: data.getAllAccounts()) {
                fw.write(String.format("%s, %s%n", account.getName(), account.getEmail()));
            }
            fw.flush();
            fw.write("Transactions\n");
            for (Transaction transaction: data.getAllTransactions()) {
                if(transaction instanceof Expenses expense) {
                    fw.write(String.format("%s, %s, %s, %s, %s%n", expense.getFoodExpenses(), expense.getRentExpenses(), expense.getEntertainmentExpenses(), expense.getTransportationExpenses(), expense.getOtherExpenses()));
                } else if (transaction instanceof Income income) {
                    fw.write(String.format("%s%n", income.getIncomeAmount()));
                }
            }
            fw.flush();
        } catch (IOException ioe) {
            return false;
        }
        return true;
    }
}

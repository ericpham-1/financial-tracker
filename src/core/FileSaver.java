package core;

import core.objects.Account;
import core.objects.Expenses;
import core.objects.Income;
import core.objects.Transaction;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {
    public static boolean save(File file, Data data) throws IOException {
        try(FileWriter fw = new FileWriter(file)) {
            fw.write("Accounts\n");
            for (Account account: data.getAllAccounts()) {
                fw.write(String.format("%s, %s%n", account.getName(), account.getEmail()));
            }
            fw.flush();
            fw.write("Transactions\n");
            for (Transaction transaction: data.getAllTransactions()) {
                if(transaction instanceof Expenses expense) {
                    fw.write(String.format("%s, %s, %s%n", expense.getDate(), expense.getAmount(), expense.getCategory()));
                } else if (transaction instanceof Income income) {
                    fw.write(String.format("%s, %s%n", income.getDate(), income.getAmount()));
                }
            }
            fw.flush();
        } catch (IOException ioe) {
            return false;
        }
        return true;
    }
}

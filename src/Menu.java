import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> options = new ArrayList<>();
    static {
        options.add("Exit");
        options.add("Add Expense (By Category)");
        options.add("Add income");
        options.add("Add a target spending limit");
        options.add("Add savings goals");

    }

    private static String optMessage = """
            Store and access monthly/weekly expenses
            \tMenu Options
            """;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);
        for (int i = 0; i < options.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, options.get(i)));
        }
        optMessage = sb.toString();
    }

    public static void menuLoop() {
        System.out.println(optMessage);
        String choice = scanner.nextLine();
        int option = Integer.parseInt(choice);
        while (option != 0) {
            if (option > 0 && option < options.size()) {
                System.out.println("Press Enter key to continue...");
                scanner.nextLine();
            }
            switch (option) {
                case 1 -> menuAddExpense();
                case 2 -> menuEnterIncome();
                case 3 -> menuSpendingLimit();
                case 4 -> menuSavingGoals();
                default -> System.out.printf("Option %d not recognized%n", option);  // if the user inputs something that is not recognized
            }
            System.out.println("Press Enter key to continue...");
            scanner.nextLine();
            System.out.println(optMessage);
             choice = scanner.nextLine();
             option = Integer.parseInt(choice);
        }
        System.out.println("Thanks for using this program.%nBye!%n");
    }

    private static void menuAddExpense() {

    }
    private static void menuEnterIncome() {

    }
    private static void menuSpendingLimit() {

    }
    private static void menuSavingGoals() {

    }
}

// test comment
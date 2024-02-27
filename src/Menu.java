import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> options = new ArrayList<>();
    static {
        options.add("Exit");
        options.add("Add Expense (by category)");
        options.add("Add income");
        options.add("View current balance");
        options.add("View transaction history");
        options.add("Add a target spending limit");
        options.add("Add savings goals");
        options.add("Calculate interest prediction");
        options.add("View account summary");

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
    // Used in menuViewAccountSummary
//    private static final String SUMMARY_FORMAT = "%-20s\t%-20s%n\t%-6s\t%-6s\t%-13s\t%-9s\t%-6s\t";
    private static final String SUMMARY_FORMAT = "%-20s %-20s %10s %10s %15s %15s %10s%n";

    private static final String ACCOUNT_HEADER = String.format("%-20s %-20s %10s %10s %15s %15s %10s%n", "NAME", "EMAIL", "FOOD", "RENT",
            "ENTERTAINMENT", "TRANSPORT", "OTHER");
    private static String ACCOUNT_SEP = "";
    static {
        for (int i = 0; i < ACCOUNT_HEADER.length(); i ++) {
            ACCOUNT_SEP += "-";
        }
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
                case 2 -> menuAddIncome();
                case 3 -> menuCurrentBalance();
                case 4 -> menuTransactionHistory();
                case 5 -> menuSpendingLimit();
                case 6 -> menuSavingGoals();
                case 7 -> menuInterestPrediction();
                case 8 -> menuViewAccountSummary();
                default -> System.out.printf("Option %d not recognized%n", option);  // if the user inputs something that is not recognized
            }
            System.out.println("Press Enter key again to continue...");
            scanner.nextLine();
            System.out.println(optMessage);
             choice = scanner.nextLine();
             option = Integer.parseInt(choice);
        }
        System.out.printf("Thanks for using this program.%nBye!%n");
    }

    private static void menuAddExpense() {
        boolean emailExists;
        System.out.println("Enter information about an expense:");
        String name = getName();
        String email = getEmail();
        int foodExpenses = getFood();
        int rentExpenses = getRent();
        int entertainmentExpenses = getEntertainment();
        int transportationExpenses = getTransportation();
        int otherExpenses = getOthers();
        emailExists = Data.storeExpenses(name, email, foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses);
        if (!emailExists) {
            System.out.println("Expense stored successfully.");
        } else {
            System.out.println("This account already exists. Please use a different email.");
        }
    }

    // Function to enter a name
    private static String getName() {
        String name;
        // Ensuring name is not empty
        do {
            System.out.println("Enter a name: ");
            name = scanner.nextLine().trim();
        } while(name.isEmpty());
        return name;
    }

    // Function to enter an email
    public static String getEmail() {
        String email;
        do {
            System.out.println("Enter an @ucalgary.ca email address: ");
            email = scanner.nextLine().trim();
        } while(!email.endsWith("@ucalgary.ca"));
        return email;
    }

    // Function to get food expenses
    private static int getFood() {
        String food;
        do {
            System.out.println("Enter your food expenses: ");
            food = scanner.nextLine().trim();
        } while (food.isEmpty());
        // Parsing for integers
        return Integer.parseInt(food);
    }

    private static int getRent() {
        String rent;
        do {
            System.out.println("Enter your rent expenses: ");
            rent = scanner.nextLine().trim();
        } while (rent.isEmpty());
        // note: all the functions will crash if not given an int value for now (will change)
        return Integer.parseInt(rent);
    }

    private static int getEntertainment() {
        String entertainment;
        do {
            System.out.println("Enter your entertainment expenses: ");
            entertainment = scanner.nextLine().trim();
        } while (entertainment.isEmpty());
        return Integer.parseInt(entertainment);
    }

    private static int getTransportation() {
        String transportation;
        do {
            System.out.println("Enter your transportation expenses: ");
            transportation = scanner.nextLine().trim();
        } while (transportation.isEmpty());
        return Integer.parseInt(transportation);
    }

    private static int getOthers() {
        String others;
        do {
            System.out.println("Enter all other expenses: ");
            others = scanner.nextLine().trim();
        } while (others.isEmpty());
        return Integer.parseInt(others);
    }

    private static void menuAddIncome() {
        System.out.println("Enter information about income: ");
        String name = getName();
        String email = getEmail();
        int incomeAmount = getIncomeAmount();
        Data.storeIncome(name, email, incomeAmount);
        System.out.println("Income stored successfully.");
    }

    private static int getIncomeAmount() {
        String income;
        do {
            System.out.println("Enter the total income amount: ");
            income = scanner.nextLine().trim();
        } while (income.isEmpty());
        // Parsing for integers
        return Integer.parseInt(income);
    }

    private static void menuCurrentBalance() {
        String email = getEmail();

        // Calculate total expenses
        int totalExpenses = getTotalExpenses(email);

        // Calculate total income
        int totalIncome = getTotalIncome(email);

        // Calculate current balance
        int currentBalance = totalIncome - totalExpenses;

        // Print current balance
        System.out.println("Current Balance for " + email + ": $" + currentBalance);
    }

    private static int getTotalExpenses(String email) {
        int totalExpenses = 0;
        ArrayList<Object[]> expenseList = Data.expenses.getOrDefault(email, new ArrayList<>());
        for (Object[] expense : expenseList) {
            int foodExpenses = (int) expense[Data.INDEX_FOOD];
            int rentExpenses = (int) expense[Data.INDEX_RENT];
            int entertainmentExpenses = (int) expense[Data.INDEX_ENTERTAINMENT];
            int transportationExpenses = (int) expense[Data.INDEX_TRANSPORTATION];
            int otherExpenses = (int) expense[Data.INDEX_OTHER];
            totalExpenses += foodExpenses + rentExpenses + entertainmentExpenses + transportationExpenses + otherExpenses;
        }
        return totalExpenses;
    }

    private static int getTotalIncome(String email) {
        int totalIncome = 0;
        ArrayList<Object[]> incomeList = Data.incomes.getOrDefault(email, new ArrayList<>());
        for (Object[] income : incomeList) {
            int incomeAmount = (int) income[Data.INDEX_INCOME_AMOUNT];
            totalIncome += incomeAmount;
        }
        return totalIncome;
    }

    private static void menuTransactionHistory() {
        // Enter email and view transaction history for that account
    }

    private static void menuSpendingLimit() {

    }

    private static void menuSavingGoals() {

    }

    private static void menuInterestPrediction() {
        // Choose account, get current balance, input interest rate and time frame, return result
    }

    private static void menuViewAccountSummary() {
        System.out.println(ACCOUNT_HEADER);
        System.out.println(ACCOUNT_SEP);

        for (ArrayList<Object[]> expenseList : Data.expenses.values()) {
            for (Object[] expense : expenseList) {
                System.out.printf(SUMMARY_FORMAT,
                        expense[Data.INDEX_NAME],
                        expense[Data.INDEX_EMAIL],
                        expense[Data.INDEX_FOOD],
                        expense[Data.INDEX_RENT],
                        expense[Data.INDEX_ENTERTAINMENT],
                        expense[Data.INDEX_TRANSPORTATION],
                        expense[Data.INDEX_OTHER]);
//                        expense[Data.INDEX_TOTAL_EXPENSES],
//                        expense[Data.INDEX_TOTAL_INCOME]);
            }
        }
    }
}
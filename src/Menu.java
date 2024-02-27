/**
 * CPSC 233 W24 Group Project Menu.java
 * Menu for the Finance Tracker
 * @author Eric Pham, May Liu, Sam Bergeron Belton
 * @email eric.pham1@ucalgary.ca, may.liu1@ucalgary.ca, sam.bergeronbelton@ucalgary.ca
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> options = new ArrayList<>();
    static {
        options.add("Exit");
        options.add("Add expense (by category)");
        options.add("Add income");
        options.add("View current balance");
        options.add("View average spending by category");
        options.add("View total spending breakdown");
        options.add("View account summary");
        options.add("Analyze account");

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
                case 4 -> menuAverageSpending();
                case 5 -> menuTotalSpending();
                case 6 -> menuViewAccountSummary();
                case 7 -> menuAccountAnalysis();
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

    /**
     * Displays the total amount of expenses for each category (Food, Rent, Entertainment, Transportation, Other)
     * based on the user's input email
     */
    private static void menuTotalSpending() {
        String email = getEmail();

        // Check if email exits in expenses
        if (Data.expenses.containsKey(email)) {
            int totalFood = Data.calculateTotalByCategory(email, "FOOD");
            int totalRent = Data.calculateTotalByCategory(email, "RENT");
            int totalEntertainment = Data.calculateTotalByCategory(email, "ENTERTAINMENT");
            int totalTransportation = Data.calculateTotalByCategory(email, "TRANSPORTATION");
            int totalOther = Data.calculateTotalByCategory(email, "OTHER");

            System.out.printf("Total Expenses for %s:%n", email);
            System.out.printf("Food: $%d%nRent: $%d%nEntertainment: $%d%nTransportation: $%d%nOther: $%d%n",
                    totalFood, totalRent, totalEntertainment, totalTransportation, totalOther);
        }
        else {
            System.out.println("No expenses were found for that email...");
        }
    }

    private static void menuAverageSpending() {
    }

    /**
     * Adds an expense entry to the data storage
     * Asks the user details such as name, email, and expense amounts for different categories
     */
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
        }
    }

    /**
     * Prompts user to enter a name and returns the input
     * @return a String representing the name
     */
    private static String getName() {
        String name;
        // Ensuring name is not empty
        do {
            System.out.println("Enter a name: ");
            name = scanner.nextLine().trim();
        } while(name.isEmpty());
        return name;
    }

    /**
     * Prompts the user to enter an email address that must end with "@ucalgary.ca" and returns the input
     * @return a String representing a valid email address
     */
    public static String getEmail() {
        String email;
        do {
            System.out.println("Enter an @ucalgary.ca email address: ");
            email = scanner.nextLine().trim();
        } while(!email.endsWith("@ucalgary.ca"));
        return email;
    }

    /**
     * Prompts the user to enter a Food expense entry and returns the integer input
     * @return An integer representing the Food expense
     */
    private static int getFood() {
        String food;
        do {
            System.out.println("Enter your food expenses: ");
            food = scanner.nextLine().trim();
        } while (food.isEmpty());
        // Parsing for integers
        return Integer.parseInt(food);
    }

    /**
     * Prompts the user to enter a Rent expense entry and returns the integer input
     * @return An integer representing the Rent expense
     */
    private static int getRent() {
        String rent;
        do {
            System.out.println("Enter your rent expenses: ");
            rent = scanner.nextLine().trim();
        } while (rent.isEmpty());
        // note: all the functions will crash if not given an int value for now (will change)
        return Integer.parseInt(rent);
    }

    /**
     * Prompts the user to enter an Entertainment expense entry and returns the integer input
     * @return An integer representing the Entertainment expense
     */
    private static int getEntertainment() {
        String entertainment;
        do {
            System.out.println("Enter your entertainment expenses: ");
            entertainment = scanner.nextLine().trim();
        } while (entertainment.isEmpty());
        return Integer.parseInt(entertainment);
    }

    /**
     * Prompts the user to enter a Transportation expense entry and returns the integer input
     * @return An integer representing the Transportation expense
     */
    private static int getTransportation() {
        String transportation;
        do {
            System.out.println("Enter your transportation expenses: ");
            transportation = scanner.nextLine().trim();
        } while (transportation.isEmpty());
        return Integer.parseInt(transportation);
    }

    /**
     * Prompts the user to enter an Other expense entry and returns the integer input
     * @return An integer representing the Other expense
     */
    private static int getOthers() {
        String others;
        do {
            System.out.println("Enter all other expenses: ");
            others = scanner.nextLine().trim();
        } while (others.isEmpty());
        return Integer.parseInt(others);
    }

    /**
     * Adds an income entry to the data storage
     * Asks the user details such as name, email and income amount
     */
    private static void menuAddIncome() {
        System.out.println("Enter information about income: ");
        String name = getName();
        String email = getEmail();
        int incomeAmount = getIncomeAmount();
        Data.storeIncome(name, email, incomeAmount);
        System.out.println("Income stored successfully.");
    }

    /**
     * Prompts user to enter an income amount and returns the integer input
     * @return An integer representing the income amount
     */
    private static int getIncomeAmount() {
        String income;
        do {
            System.out.println("Enter the total income amount: ");
            income = scanner.nextLine().trim();
        } while (income.isEmpty());
        // Parsing for integers
        return Integer.parseInt(income);
    }

    /**
     * Displays the current balance of the user by calculating the total expenses and total income,
     * then subtracting total income by total expenses
     * Prompts the user to enter an email address to identify the account
      */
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

    /**
     * Calculates the total expenses from the user
     * @param email email address to identify the user account
     * @return The total expenses for the user
     */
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

    /**
     * Calculates the total income from the user
     * @param email email address to identify the user account
     * @return The total income for the user
     */
    private static int getTotalIncome(String email) {
        int totalIncome = 0;
        ArrayList<Object[]> incomeList = Data.incomes.getOrDefault(email, new ArrayList<>());
        for (Object[] income : incomeList) {
            int incomeAmount = (int) income[Data.INDEX_INCOME_AMOUNT];
            totalIncome += incomeAmount;
        }
        return totalIncome;
    }

    /**
     * Displays a table representing a summary of user accounts, showing names, email addresses, expenses by category,
     * total income and total expenses
     */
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
                        expense[Data.INDEX_OTHER],
                        expense[Data.INDEX_TOTAL_INCOME],
                        expense[Data.INDEX_TOTAL_EXPENSE]);

            }
        }
    }

    /**
     * Analyzes the user's financial status based on current balance
     * Prints a message indicating the user's financial situation, such as being in debt, having a low balance, or being rich
     */
    private static void menuAccountAnalysis() {
        String email = getEmail();

        // Calculate total expenses
        int totalExpenses = getTotalExpenses(email);

        // Calculate total income
        int totalIncome = getTotalIncome(email);

        // Calculate current balance
        int currentBalance = totalIncome - totalExpenses;

        // Print current balance
        System.out.println("Current Balance: $" + currentBalance);

        // Print message based on balance range
        if (currentBalance <= 0) {
            System.out.println("You are in debt.");
        } else if (currentBalance <= 50) {
            System.out.println("Low balance.");
        } else if (currentBalance <= 1000) {
            System.out.println("Balance is healthy.");
        } else {
            System.out.println("You are rich!");
        }
    }
}
package core;

import core.objects.Expenses;
import core.objects.Income;
import core.util.FileLoader;
import core.util.FileSaver;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.io.File;

/**
 * CPSC 233 W24 Group Project core.Menu.java
 * core.Menu for the Finance Tracker
 * @author Eric Pham, May Liu, Sam Bergeron Belton
 * @email eric.pham1@ucalgary.ca, may.liu1@ucalgary.ca, sam.bergeronbelton@ucalgary.ca
 * @version 1.0
 */

public class Menu {

    private static Data data = new Data();
    public static Data getData() {
        return data;
    }
    // Scanner for user input
    private static final Scanner scanner = new Scanner(System.in);
    // ArrayList of menu options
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
        options.add("Save Data");
        options.add("Load Data");
    }

    // Message at the beginning of menu
    private static String optMessage = """
            Store and access monthly/weekly expenses
            \tMenu Options
            """;

    // Building the menu message
    static {
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);
        for (int i = 0; i < options.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, options.get(i)));
        }
        optMessage = sb.toString();
    }

    // Formatting for menuViewAccountSummary
    private static final String SUMMARY_FORMAT = "%-20s %-20s %10s %10s %15s %15s %10s%n";

    // Header for menuViewAccountSummary
    private static final String ACCOUNT_HEADER = String.format("%-20s %-20s %10s %10s %15s %15s %10s%n", "NAME", "EMAIL", "FOOD", "RENT",
            "ENTERTAINMENT", "TRANSPORT", "OTHER");

    // Separator for menuViewAccountSummary
    private static String ACCOUNT_SEP = "";
    static {
        for (int i = 0; i < ACCOUNT_HEADER.length(); i ++) {
            ACCOUNT_SEP += "-";
        }
    }

    public static void menuLoop(File file) {
        if (file != null) {
            load(file);
        }

        // Print menu options
        System.out.println(optMessage);

        // Read user's choice from input
        String choice = scanner.nextLine();

        while (!choice.equals("0")) {
            try {
                int option = Integer.parseInt(choice);
                // Check if option is within valid range
                if (option > 0 && option < options.size()) {
                    System.out.println("Press Enter key to continue...");
                    scanner.nextLine();
                }
                // Execute the selected menu option
                switch (option) {
                    case 1 -> menuAddExpense();
                    case 2 -> menuAddIncome();
                    case 3 -> menuCurrentBalance();
                    case 4 -> menuAverageSpendingByCategory();
                    case 5 -> menuSpendingBreakdown();
                    case 6 -> menuViewAccountSummary();
                    case 7 -> menuAccountAnalysis();
                    case 8 -> menuSaveData();
                    case 9 -> menuLoadData();
                    default -> {
                        System.out.printf("Option %d not recognized%n", option);  // if the user inputs something that is not recognized
                        System.out.println("Please enter a valid option");
                    }
                }
            } catch (NumberFormatException e) {
                // if the user enters an invalid option type (e.g. String type)
                System.out.println("Invalid input. Enter a number.");
            }

                // Prompt the user to press enter to continue
                System.out.println("Press Enter key to continue...");
                scanner.nextLine();
                System.out.println(optMessage);

                // Read user's choice for the next iteration
                choice = scanner.nextLine();

            }
        System.out.printf("Thanks for using this program.%nBye!%n");
    }

    private static void menuLoadData() {
        try {
                load();
            } catch (IOException e) {
                System.out.println("Failed to load data: " + e.getMessage());
            }
    }

    private static void menuSaveData() {
        try {
            save();
        } catch (IOException e) {
            System.out.println("Failed to save data: " + e.getMessage());
        }
    }


    /**
     * Calculates the total expenses for each specific category and email
     *
     * @param email    core.objects.User's email address
     * @param category The expense category
     * @return The total expenses for the specified category and associated email
     */
    public static double calculateSpendingBreakdown(String email, String category) {
        double totalExpense = 0;

        // Check if the email is associated with expenses
        List<Expenses> expensesList = data.getExpenses().get(email);
        if (expensesList != null) {
            for (Expenses expense : expensesList) {
                switch (category.toUpperCase()) {
                    case "FOOD":
                        totalExpense += expense.getFoodExpenses();
                        break;
                    case "RENT":
                        totalExpense += expense.getRentExpenses();
                        break;
                    case "ENTERTAINMENT":
                        totalExpense += expense.getEntertainmentExpenses();
                        break;
                    case "TRANSPORTATION":
                        totalExpense += expense.getTransportationExpenses();
                        break;
                    case "OTHER":
                        totalExpense += expense.getOtherExpenses();
                        break;
                    default:
                        System.out.printf("core.objects.Category %s not recognized%n", category);
                }
            }
        }
        return totalExpense;
    }

    /**
     * Displays the total amount of expenses for each category (Food, Rent, Entertainment, Transportation, Other)
     * based on the user's input email
     */
    private static void menuSpendingBreakdown() {
        String email = getEmail();

        // Check if email exits in expenses
        if (data.getExpenses().containsKey(email)) {
            double totalFood = calculateSpendingBreakdown(email, "FOOD");
            double totalRent = calculateSpendingBreakdown(email, "RENT");
            double totalEntertainment = calculateSpendingBreakdown(email, "ENTERTAINMENT");
            double totalTransportation = calculateSpendingBreakdown(email, "TRANSPORTATION");
            double totalOther = calculateSpendingBreakdown(email, "OTHER");

            // Prints total expenses
            System.out.printf("Total Expenses for %s:%n", email);
            System.out.printf("Food: $%.2f%nRent: $%.2f%nEntertainment: $%.2f%nTransportation: $%.2f%nOther: $%.2f%n",
                    totalFood, totalRent, totalEntertainment, totalTransportation, totalOther);
        }
        else {
            // If no expenses are found
            System.out.println("No expenses were found for that email...");
        }
    }

    /**
     * Adds an expense entry to the data storage
     * Asks the user details such as name, email, and expense amounts for different categories
     */
    private static void menuAddExpense() {
        boolean emailExists;
        // Prompt user to enter info
        System.out.println("Enter information about an expense:");
        // Get user inputs for name, email, and each category of expenses
        String name = getName();
        String email = getEmail();
        double foodExpenses = getFood();
        double rentExpenses = getRent();
        double entertainmentExpenses = getEntertainment();
        double transportationExpenses = getTransportation();
        double otherExpenses = getOthers();

        // Create an Expenses object
        Expenses expense = new Expenses(name, email, foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses);
        // Store expenses and check if email already exists
        emailExists = data.storeExpenses(expense);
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
            // Make sure it's a ucalgary email
        } while(!email.endsWith("@ucalgary.ca"));
        return email;
    }

    /**
     * Prompts the user to enter a Food expense entry and returns the double input
     * @return An integer representing the Food expense
     */
    private static double getFood() {
        double food;
        do {
            System.out.println("Enter your food expenses: ");
            food = Double.parseDouble(scanner.nextLine().trim());
        } while (food <= 0);
        return food;
    }

    /**
     * Prompts the user to enter a Rent expense entry and returns the double input
     * @return A double representing the Rent expense
     */
    private static double getRent() {
        double rent;
        do {
            System.out.println("Enter your rent expenses: ");
            rent = Double.parseDouble(scanner.nextLine().trim());
        } while (rent <= 0); // Ensure input is positive
        return rent;
    }

    /**
     * Prompts the user to enter an Entertainment expense entry and returns the double input
     * @return A double representing the Entertainment expense
     */
    private static double getEntertainment() {
        double entertainment;
        do {
            System.out.println("Enter your entertainment expenses: ");
            entertainment = Double.parseDouble(scanner.nextLine().trim());
        } while (entertainment <= 0); // Ensure input is positive
        return entertainment;
    }

    /**
     * Prompts the user to enter a Transportation expense entry and returns the double input
     * @return A double representing the Transportation expense
     */
    private static double getTransportation() {
        double transportation;
        do {
            System.out.println("Enter your transportation expenses: ");
            transportation = Double.parseDouble(scanner.nextLine().trim());
        } while (transportation <= 0); // Ensure input is positive
        return transportation;
    }

    /**
     * Prompts the user to enter an Other expense entry and returns the double input
     * @return A double representing the Other expense
     */
    private static double getOthers() {
        double others;
        do {
            System.out.println("Enter all other expenses: ");
            others = Double.parseDouble(scanner.nextLine().trim());
        } while (others <= 0); // Ensure input is positive
        return others;
    }

    /**
     * Adds an income entry to the data storage
     * Asks the user details such as name, email and income amount
     */
    private static void menuAddIncome() {
        boolean emailExists;
        System.out.println("Enter information about income: ");
        String name = getName();
        String email = getEmail();

        // Create an Income object
        Income income = new Income(name, email, getIncomeAmount());

        emailExists = data.storeIncome(income);
        if (!emailExists) {
            System.out.println("Income stored successfully.");
        }
    }

    /**
     * Prompts user to enter an income amount and returns the double input
     * @return A double representing the income amount
     */
    private static double getIncomeAmount() {
        double income;
        do {
            System.out.println("Enter the total income amount: ");
            income = Double.parseDouble(scanner.nextLine().trim());
        } while (income <= 0); // Ensures the input is positive
        return income;
    }

    /**
     * Displays the current balance of the user by calculating the total expenses and total income,
     * then subtracting total income by total expenses
     * Prompts the user to enter an email address to identify the account
     */
    private static void menuCurrentBalance() {
        String email = getEmail();

        // Calculate total expenses
        double totalExpenses = getTotalExpenses(email);

        // Calculate total income
        double totalIncome = getTotalIncome(email);

        // Calculate current balance
        double currentBalance = totalIncome - totalExpenses;

        // Print current balance
        System.out.println("Current Balance for " + email + ": $" + currentBalance);
    }

    /**
     * Calculates the total expenses from the user
     * @param email email address to identify the user account
     * @return The total expenses for the user
     */
    private static double getTotalExpenses(String email) {
        // Initialize total expenses
        double totalExpenses = 0;
        // Retrieve the arrayList of expenses for the given email
        ArrayList<Expenses> expenseList = data.getExpenses().getOrDefault(email, new ArrayList<>());
        // Iterate through the expense entries and sum them by category
        for (Expenses expense : expenseList) {
            // Extract each expense entry
            double foodExpenses = expense.getFoodExpenses();
            double rentExpenses = expense.getRentExpenses();
            double entertainmentExpenses = expense.getEntertainmentExpenses();
            double transportationExpenses = expense.getTransportationExpenses();
            double otherExpenses = expense.getOtherExpenses();
            // Add the expenses from all categories
            totalExpenses += foodExpenses + rentExpenses + entertainmentExpenses + transportationExpenses + otherExpenses;
        }
        // Return total expenses
        return totalExpenses;
    }

    /**
     * Calculates the total income from the user
     * @param email email address to identify the user account
     * @return The total income for the user
     */
    private static double getTotalIncome(String email) {
        // Initialize total income to 0
        double totalIncome = 0;
        // Retrieve the arrayList of incomes for the given email
        ArrayList<Income> incomeList = data.getIncomes().getOrDefault(email, new ArrayList<>());
        // Iterate through the income entries and sum them
        for (Income income : incomeList) {
            double incomeAmount = income.getIncomeAmount();
            // Add the income entries together
            totalIncome += incomeAmount;
        }
        // Return total income
        return totalIncome;
    }

    /**
     * Displays a table representing a summary of user accounts, showing names, email addresses, expenses by category,
     * total income and total expenses
     */
    static void menuViewAccountSummary() {
        // Print account header with column names
        System.out.println(ACCOUNT_HEADER);
        // Print separator line between header and data rows
        System.out.println(ACCOUNT_SEP);

        // Iterate through each list of expenses for each user
        for (ArrayList<Expenses> expenseList : data.getExpenses().values()) {
            // Iterate through each expense entry in the list
            for (Expenses expense : expenseList) {
                // Print the summary format with data from the expense entry
                System.out.printf(SUMMARY_FORMAT,
                    expense.getName(),
                    expense.getEmail(),
                    expense.getFoodExpenses(),
                    expense.getRentExpenses(),
                    expense.getEntertainmentExpenses(),
                    expense.getTransportationExpenses(),
                    expense.getOtherExpenses());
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
        double totalExpenses = getTotalExpenses(email);
        // Calculate total income
        double totalIncome = getTotalIncome(email);
        // Calculate current balance
        double currentBalance = totalIncome - totalExpenses;

        // Print current balance
        System.out.printf("Current Balance: $%.2f%n", currentBalance);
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

    /**
     * Displays the average spending for each category based on the user's email.
     */
    private static void menuAverageSpendingByCategory() {
        String email = getEmail();
        // Check if email exits in expenses
        if (data.getExpenses().containsKey(email)) {
            // Calculate total spending for each category
            double totalFood = calculateSpendingBreakdown(email, "FOOD");
            double totalRent = calculateSpendingBreakdown(email, "RENT");
            double totalEntertainment = calculateSpendingBreakdown(email, "ENTERTAINMENT");
            double totalTransportation = calculateSpendingBreakdown(email, "TRANSPORTATION");
            double totalOther = calculateSpendingBreakdown(email, "OTHER");
            // Get the number of entries for this email
            int numEntries = data.getExpenses().get(email).size();
            // Print average spending for each category
            System.out.printf("Average Spending for %s:%n", email);
            System.out.printf("Food: $%.2f%nRent: $%.2f%nEntertainment: $%.2f%nTransportation: $%.2f%nOther: $%.2f%n",
                    totalFood / numEntries, totalRent / numEntries, totalEntertainment / numEntries,
                    totalTransportation / numEntries, totalOther / numEntries);
        } else {
            // If no expenses were found
            System.out.println("No expenses were found for that email...");
        }
    }

    private static void save() throws IOException {
        String filename;
        File file;
        do {
            do {
                System.out.println("Enter a filename: ");
                filename = scanner.nextLine().trim();
            } while(filename.isEmpty());
            file = new File(filename);
        }while(file.exists() && !file.canWrite());
        if (FileSaver.save(file, data)) {
            System.out.printf("Saved to file %s%n", file);
        } else {
            System.out.printf("Failed to save to file %s%n", file);
        }
    }

    private static void load() throws IOException {
        String filename;
        File file;
        do {
            do {
                System.out.println("Enter a filename: ");
                filename = scanner.nextLine().trim();
            } while(filename.isEmpty());

            file = new File(filename);
        }while(!file.exists() || !file.canRead());
        Data data = FileLoader.load(file);
        load(file);
    }

    private static void load(File file) {
        Data data = FileLoader.load(file);
        if (data == null) {
            System.err.printf("Failed to load data from file %s%n" + file);
        } else {
            System.out.println("Successfully loaded data from file %s%n" + file);
            Menu.data = data;
        }
    }

}
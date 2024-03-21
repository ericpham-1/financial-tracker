import core.Data;
import core.Menu;
import core.objects.Expenses;
import core.objects.Income;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DataTest {

    // False = no errors
    // True = errors
    private Data data;

    @BeforeEach
    void setUp() {
        data = new Data();
    }

    @org.junit.jupiter.api.Test
    void testStoreExpenses1() {
        Expenses newExpense1 = new Expenses("Bob John", "bobjohn@ucalgary.ca", 100, 200, 150, 50, 75);
        boolean result1 = data.storeExpenses(newExpense1);
        assertFalse(result1);
    }

    @org.junit.jupiter.api.Test
    void testStoreExpenses2() {
        Expenses newExpense2 = new Expenses("Bob John", "bobjohn@ucalgary.ca", 50, 100, 75, 25, 50);
        boolean result2 = data.storeExpenses(newExpense2);
        assertFalse(result2);
    }

    @org.junit.jupiter.api.Test
        void testStoreExpenses3() {
        Expenses newExpense3 = new Expenses("steve clifftop", "sclifftop@ucalgary.ca", 0, 0, 0, 0, 0);
        boolean result3 = data.storeExpenses(newExpense3);
        assertFalse(result3);
    }

    @org.junit.jupiter.api.Test
        void testStoreExpenses4() {
            Expenses newExpense4 = new Expenses("jonathan hobson", "jon.hobson@ucalgary.ca", -50, -100, -75, -25, -50);
            boolean result4 = data.storeExpenses(newExpense4);
            assertFalse(result4, "Expenses should be stored successfully for negative values.");
        }
    @org.junit.jupiter.api.Test
    void testStoreExpenses5() {
        Expenses newExpense5 = new Expenses("may", "may.liu1@ucalgary.ca", 12.257, 54.224456, 1.111111, 2.346, 50);
        boolean result5 = data.storeExpenses(newExpense5);
        assertFalse(result5, "Expenses should be stored successfully for values with more than 2 decimal points.");
    }

    @org.junit.jupiter.api.Test
    void testStoreExpenses6() {
        Expenses newExpense6 = new Expenses("p", "p@ucalgary.ca", 1000, 2000, 1500, 500, 750);
        boolean result6 = data.storeExpenses(newExpense6);
        assertFalse(result6, "Expenses should be stored successfully for large values.");
    }

    // -------------------------------------------------------------------------------------

    @org.junit.jupiter.api.Test
    void testStoreIncome1() {
        Income newIncome1 = new Income("Steve Jobs", "stevejobs@ucalgary.ca", 3000);
        boolean result1 = data.storeIncome(newIncome1);
        assertFalse(result1);
    }


    @org.junit.jupiter.api.Test
    void testStoreIncome2() {
        Income newIncome2 = new Income("Steve Jobs", "stevejobs@ucalgary.ca", 200);
        boolean result2 = data.storeIncome(newIncome2);
        assertFalse(result2);
    }

    @org.junit.jupiter.api.Test
    void testStoreIncome3() {
        Income newIncome3 = new Income("Steve Jobs", "stevejobs@ucalgary.ca", -60);
        boolean result3 = data.storeIncome(newIncome3);
        assertFalse(result3);
    }

    @org.junit.jupiter.api.Test
    void storeIncome4() {
        Income newIncome4 = new Income("sam belton", "sambelton1@ucalgary.ca", 232.23726318736812736);
        boolean result4 = data.storeIncome(newIncome4);
        assertFalse(result4);
    }

    @org.junit.jupiter.api.Test
    void storeIncome5() {
        Income newIncome5 = new Income("may liu", "mayliu@ucalgary.ca", 1000000);
        boolean result5 = data.storeIncome(newIncome5);
        assertFalse(result5);
    }

    @org.junit.jupiter.api.Test
    void storeIncome6() {
        Income newIncome6 = new Income("eric pham", "ericpham@ucalgary.ca", 0);
        boolean result6 = data.storeIncome(newIncome6);
        assertFalse(result6);
    }

//     -------------------------------------------------------------------------------------

    @org.junit.jupiter.api.Test
    void calculateSpendingBreakdown1() {
        String testEmail = "bobjohn@ucalgary.ca";
        Expenses expense1 = new Expenses("Bob John", testEmail, 200, 0, 0, 0, 0);
        Menu.getData().storeExpenses(expense1); // Assuming there's a public static Data instance in Menu
        double actual = Menu.calculateSpendingBreakdown(testEmail, "FOOD");
        double expected = 200;
        assertEquals(expected, actual);
    }


    @org.junit.jupiter.api.Test
    void calculateSpendingBreakdown2() {
        String testEmail = "sam@ucalgary.ca";
        Expenses expense2 = new Expenses("Samuel", testEmail, 200, 300, 400, 500, 600);
        Menu.getData().storeExpenses(expense2);
        assertEquals(200, Menu.calculateSpendingBreakdown(testEmail, "FOOD"));
        assertEquals(300, Menu.calculateSpendingBreakdown(testEmail, "RENT"));
        assertEquals(400, Menu.calculateSpendingBreakdown(testEmail, "ENTERTAINMENT"));
        assertEquals(500, Menu.calculateSpendingBreakdown(testEmail, "TRANSPORTATION"));
        assertEquals(600, Menu.calculateSpendingBreakdown(testEmail, "OTHER"));
    }

    @org.junit.jupiter.api.Test
    void calculateSpendingBreakdown3() {
        String testEmail = "may@ucalgary.ca";
        Expenses expense3 = new Expenses("May", testEmail, 0, 0, 0, 0, 0);
        Menu.getData().storeExpenses(expense3);
        assertEquals(0, Menu.calculateSpendingBreakdown(testEmail, "RENT"));
    }
    @org.junit.jupiter.api.Test
    void calculateSpendingBreakdown4() {
        String testEmail = "fam@ucalgary.ca";
        Expenses expense1 = new Expenses("fam", testEmail, 100.0, 0.0,0.0,0.0,0.0);
        Expenses expense2 = new Expenses("fam", testEmail, 0.0,200.0,0.0,0.0,0.0);
        Expenses expense3 = new Expenses("fam", testEmail, 0.0,0.0,150.0, 0.0,0.0);
        Menu.getData().storeExpenses(expense1);
        Menu.getData().storeExpenses(expense2);
        Menu.getData().storeExpenses(expense3);
        assertEquals(0.0, Menu.calculateSpendingBreakdown(testEmail, "FOOD"));
        assertEquals(0.0, Menu.calculateSpendingBreakdown(testEmail, "RENT"));
        assertEquals(150.0, Menu.calculateSpendingBreakdown(testEmail, "ENTERTAINMENT"));
    }

    @org.junit.jupiter.api.Test
    void calculateSpendingBreakdown5() {
        String testEmail = "nah@ucalgary.ca";
        Expenses expense = new Expenses("Nah", testEmail,50.0, 0.0, 0.0,0.0,0.0);
        Menu.getData().storeExpenses(expense);
        assertEquals(0.0, Menu.calculateSpendingBreakdown(testEmail, "RENT"));
    }

}
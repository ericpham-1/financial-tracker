import core.Data;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DataTest {

    // False = no errors
    // True = errors

    @org.junit.jupiter.api.Test
    void testStoreExpenses1() {
        // Test case 1.1: Store expenses for a new email
        assertFalse(Data.storeExpenses("bob joe", "bobjoe@ucalgary.ca", 100, 200, 150, 50, 75));
        // Test case 1.2: Store expenses for an existing email
        assertFalse(Data.storeExpenses("bob joe", "bobjoe@ucalgary.ca", 50, 100, 75, 25, 50));
    }

    @org.junit.jupiter.api.Test
        void testStoreExpenses2() {
        // Test case 2: Store expenses with zero values
        assertFalse(Data.storeExpenses("steve clifftop", "sclifftop@ucalgary.ca", 0, 0, 0, 0, 0));
    }

    @org.junit.jupiter.api.Test
        void testStoreExpenses3() {
        // Test case 3: Store expenses with negative values
        assertFalse(Data.storeExpenses("jonathan hobson", "jon.hobson@ucalgary.ca", -50, -100, -75, -25, -50));
    }

    @org.junit.jupiter.api.Test
    void testStoreExpenses4() {
        // Test case 4: Store expenses with large values
        assertFalse(Data.storeExpenses("p", "p@ucalgary.ca", 1000, 2000, 1500, 500, 750));
    }

    @org.junit.jupiter.api.Test
    void testStoreExpenses5() {
        // Test case 5: Store expenses with more than 2 decimal points
        assertFalse(Data.storeExpenses("may", "may.liu1@ucalgary.ca", 12.257, 54.224456, 1.111111, 2.346, 50));
    }

    // -------------------------------------------------------------------------------------

    @org.junit.jupiter.api.Test
    void storeIncome() {
        // Test case 1.1: Store income for a new email
        assertFalse(Data.storeIncome("steve jobs", "stevejobs@ucalgary.ca", 3000));
        // Test case 1.2: Store income for an existing email
        assertFalse(Data.storeIncome("steve jobs", "stevejobs@ucalgary.ca", 200));
    }

    @org.junit.jupiter.api.Test
    void storeIncome2() {
        // Test case 2: Store negative income for an existing email
        assertFalse(Data.storeIncome("steve jobs", "stevejobs@ucalgary.ca", -60));
    }

    @org.junit.jupiter.api.Test
    void storeIncome3() {
        // Test case 3: Store income with decimals for a new email
        assertFalse(Data.storeIncome("sam belton", "sambelton1@ucalgary.ca", 232.23726318736812736));
    }

    @org.junit.jupiter.api.Test
    void storeIncome4() {
        // Test case 4: Store a large income for a new email
        assertFalse(Data.storeIncome("may liu", "mayliu@ucalgary.ca", 1000000));
    }

    @org.junit.jupiter.api.Test
    void storeIncome5() {
        // Test case 5: Store an income of 0
        assertFalse(Data.storeIncome("eric pham", "ericpham@ucalgary.ca", 0));
    }

    // -------------------------------------------------------------------------------------

    @Test
    void calculateSpendingBreakdown1() {
        // test case 1: display proper expense for one category
        String testEmail = "bobjohn@ucalgary.ca";
        String testCategory = "FOOD";

        Data.storeExpenses("Bob John", testEmail, 200,0,0,0,0);
        double actual = Data.calculateSpendingBreakdown(testEmail, testCategory);
        double expected = 200;

        assertEquals(expected, actual);
    }

    @Test
    void calculateSpendingBreakdown2() {
        // test case 2: display proper expense for all categories
        String testEmail = "sam@ucalgary.ca";

        Data.storeExpenses("Samuel", testEmail, 200,300,400,500,600);

        assertEquals(200, Data.calculateSpendingBreakdown(testEmail, "FOOD"));
        assertEquals(300, Data.calculateSpendingBreakdown(testEmail, "RENT"));
        assertEquals(400, Data.calculateSpendingBreakdown(testEmail, "ENTERTAINMENT"));
        assertEquals(500, Data.calculateSpendingBreakdown(testEmail, "TRANSPORTATION"));
        assertEquals(600, Data.calculateSpendingBreakdown(testEmail, "OTHER"));

    }

    @Test
    void calculateSpendingBreakdown3() {
        // test case 3: display proper amount if there are no expenses in categories
        String testEmail = "may@ucalgary.ca";

        Data.storeExpenses("Samuel", testEmail, 0,0,0,0,0);

        assertEquals(0, Data.calculateSpendingBreakdown(testEmail, "RENT"));
    }

}
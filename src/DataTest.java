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

    @org.junit.jupiter.api.Test
    void getAccountSummary1() {
    }

    @org.junit.jupiter.api.Test
    void getAccountSummary2() {
    }

    @org.junit.jupiter.api.Test
    void getAccountSummary3() {
    }

    @org.junit.jupiter.api.Test
    void getAccountSummary4() {
    }

    @org.junit.jupiter.api.Test
    void getAccountSummary5() {
    }

    // -------------------------------------------------------------------------------------

    @Test
    void calculateTotalByCategory1() {
    }

    @Test
    void calculateTotalByCategory2() {
    }

    @Test
    void calculateTotalByCategory3() {
    }

    @Test
    void calculateTotalByCategory4() {
    }

    @Test
    void calculateTotalByCategory5() {
    }

}
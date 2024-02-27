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
    }

    @org.junit.jupiter.api.Test
    void getAccountSummary() {
    }

    @Test
    void calculateTotalByCategory() {
    }

}
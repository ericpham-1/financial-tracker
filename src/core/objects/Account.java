package core.objects;
import java.util.Objects;

/**
 * Abstract class to represent a financial transaction in the finance tracker system.
 * This class will be extended by specific types of transactions such as Income and Expense.
 */
public abstract class Account {
    private String name;
    private String email;

    /**
     * Constructor for a Account object.
     *
     */
    public Account(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        // Checks if the objects are the same, meaning they are equal
        if (this == o) return true;
        // If the objects are not the same, they are not equal
        if (o == null || getClass() != o.getClass()) return false;
        // Casting the object to an Account in order to compare
        Account account = (Account) o;
        // Two objects that have the same name and email are considered equal
        return Objects.equals(name, account.name) &&
                Objects.equals(email, account.email);
    }

    @Override
    public int hashCode() {
        // Hashcode based on name and email
        return Objects.hash(name, email);
    }
}

package core.objects;

import java.time.LocalDateTime;

public class Expenses extends Transaction {
    private double foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses;

    public Expenses(LocalDateTime date, String name, String email, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses, String category) {
        // Since Expenses is a specific type of Transaction, we need to calculate the total amount
        // and pass it along with the other required parameters to the super constructor.
        super(date, name, email, foodExpenses + rentExpenses + entertainmentExpenses + transportationExpenses + otherExpenses, category);
        this.foodExpenses = foodExpenses;
        this.rentExpenses = rentExpenses;
        this.entertainmentExpenses = entertainmentExpenses;
        this.transportationExpenses = transportationExpenses;
        this.otherExpenses = otherExpenses;
    }

    // Getters for each type of expense
    public double getFoodExpenses() {
        return foodExpenses;
    }

    public double getRentExpenses() {
        return rentExpenses;
    }

    public double getEntertainmentExpenses() {
        return entertainmentExpenses;
    }

    public double getTransportationExpenses() {
        return transportationExpenses;
    }

    public double getOtherExpenses() {
        return otherExpenses;
    }

    @Override
    public String getDetails() {
        return String.format("Expenses{food=%f, rent=%f, entertainment=%f, transportation=%f, other=%f, total=%f, category=%s}",
                foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses, getAmount(), getCategory());
    }
}

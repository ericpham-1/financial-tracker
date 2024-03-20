package core.objects;

import java.time.LocalDateTime;

public class Expenses extends Transaction{
    private double foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses;
    private LocalDateTime timestamp;

    public Expenses(String name, String email, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses, LocalDateTime timestamp) {
        super(name,email);
        this.foodExpenses = foodExpenses;
        this.rentExpenses = rentExpenses;
        this.entertainmentExpenses = entertainmentExpenses;
        this.transportationExpenses = transportationExpenses;
        this.otherExpenses = otherExpenses;
        this.timestamp = timestamp;
    }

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

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "core.objects.ExpensesList{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", foodExpenses=" + foodExpenses +
                ", rentExpenses=" + rentExpenses +
                ", entertainmentExpenses=" + entertainmentExpenses +
                ", transportationExpenses=" + transportationExpenses +
                ", otherExpenses=" + otherExpenses +
                ", timestamp=" + timestamp +
                '}';
    }
}
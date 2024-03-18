package core.objects;

import java.time.LocalDateTime;

public class ExpensesList {
    private String name, email;
    private double foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses;
    private LocalDateTime timestamp;

    public ExpensesList(String name, String email, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses, LocalDateTime timestamp) {
        this.name = name;
        this.email = email;
        this.foodExpenses = foodExpenses;
        this.rentExpenses = rentExpenses;
        this.entertainmentExpenses = entertainmentExpenses;
        this.transportationExpenses = transportationExpenses;
        this.otherExpenses = otherExpenses;
        this.timestamp = timestamp;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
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
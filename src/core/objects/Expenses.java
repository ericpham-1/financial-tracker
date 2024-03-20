package core.objects;

import java.time.LocalDateTime;

public class Expenses extends Transaction{
    private double foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses;


    public Expenses(LocalDateTime date, String name, String email, double amount, String category, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses) {
        super(date, name, email, amount);
        this.foodExpenses = foodExpenses;
        this.rentExpenses = rentExpenses;
        this.entertainmentExpenses = entertainmentExpenses;
        this.transportationExpenses = transportationExpenses;
        this.otherExpenses = otherExpenses;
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
                '}';
    }
}
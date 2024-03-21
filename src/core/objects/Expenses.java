package core.objects;

public class Expenses extends Transaction{
    private double foodExpenses, rentExpenses, entertainmentExpenses, transportationExpenses, otherExpenses;


    public Expenses(String name, String email, double foodExpenses, double rentExpenses, double entertainmentExpenses, double transportationExpenses, double otherExpenses) {
        super(name, email);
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
    public void setFoodExpenses(double foodExpenses) {
        this.foodExpenses = foodExpenses;
    }

    public void setRentExpenses(double rentExpenses) {
        this.rentExpenses = rentExpenses;
    }

    public void setEntertainmentExpenses(double entertainmentExpenses) {
        this.entertainmentExpenses = entertainmentExpenses;
    }

    public void setTransportationExpenses(double transportationExpenses) {
        this.transportationExpenses = transportationExpenses;
    }

    public void setOtherExpenses(double otherExpenses) {
        this.otherExpenses = otherExpenses;
    }

    @Override
    public String toString() {
        return "Expenses{" +
                "foodExpenses=" + foodExpenses +
                ", rentExpenses=" + rentExpenses +
                ", entertainmentExpenses=" + entertainmentExpenses +
                ", transportationExpenses=" + transportationExpenses +
                ", otherExpenses=" + otherExpenses +
                '}';
    }
}
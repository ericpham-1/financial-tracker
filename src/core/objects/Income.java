package core.objects;

import java.util.Objects;

public class Income extends Transaction{
    private double incomeAmount;
    public Income(String name, String email, double incomeAmount) {
        super(name, email);
        this.incomeAmount = incomeAmount;
    }

    public double getIncomeAmount() {
        return incomeAmount;
    }

    @Override
    public String toString() {
        return "Income{" +
                "incomeAmount=" + incomeAmount +
                '}';
    }
}

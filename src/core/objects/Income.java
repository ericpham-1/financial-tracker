package core.objects;

import java.time.LocalDateTime;

public class Income extends Transaction{
    private double incomeAmount;
    private LocalDateTime timestamp;
    public Income(String name, String email, double incomeAmount, LocalDateTime timestamp) {
        super(name, email);
        this.incomeAmount = incomeAmount;
        this.timestamp = timestamp;
    }


    public double getIncomeAmount() {
        return incomeAmount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}

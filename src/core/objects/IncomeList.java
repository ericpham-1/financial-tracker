package core.objects;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class IncomeList {
    private String name, email;
    private double incomeAmount;
    private LocalDateTime timestamp;
    public IncomeList(String name, String email, double incomeAmount, LocalDateTime timestamp) {
        this.name = name;
        this.email = email;
        this.incomeAmount = incomeAmount;
        this.timestamp = timestamp;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getIncomeAmount() {
        return incomeAmount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}

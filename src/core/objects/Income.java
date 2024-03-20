package core.objects;

import java.time.LocalDateTime;

public class Income extends Transaction{
    public Income(LocalDateTime date, String name, String email, double amount) {
        super(date, name, email, amount);
    }
}

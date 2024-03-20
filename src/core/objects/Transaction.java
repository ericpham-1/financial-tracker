package core.objects;

public abstract class Transaction {
    private String name, email;


    public Transaction(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

}

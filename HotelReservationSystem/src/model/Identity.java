package model;

public class Identity {
    private String id;

    public Identity(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identity cannot be empty");
        }
        this.id = id;
    }

    public String getId() {
        return id;
    }
    public CreditCard getCreditCard() {
        return creditCard;
    }
}

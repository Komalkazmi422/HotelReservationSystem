package model;

public class CreditCard {
    private String number;

    public CreditCard(String number) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("Credit card number cannot be empty");
        }
        this.number = number;
    }

    public String getNumber() {
        return number;
    }
}

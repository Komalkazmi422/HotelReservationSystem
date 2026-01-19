package model;

public class Money {
    private double amount;

    public Money(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Money must be positive");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}


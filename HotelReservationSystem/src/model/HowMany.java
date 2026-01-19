package model;

public class HowMany {
    private int number;

    public HowMany(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
        this.number = number;
    }

    public int getNumber() {
        return number;
    }
}

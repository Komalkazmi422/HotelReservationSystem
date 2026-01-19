package model;

public class ReserverPayer {
    private CreditCard creditCardDetails;
    private Identity id;

    public ReserverPayer(CreditCard creditCardDetails, Identity id) {
        if (creditCardDetails == null || id == null) {
            throw new IllegalArgumentException("Payer details cannot be null");
        }
        this.creditCardDetails = creditCardDetails;
        this.id = id;
    }

    public static ReserverPayer create(CreditCard creditCardDetails, Identity id) {
        return new ReserverPayer(creditCardDetails, id);
    }
}

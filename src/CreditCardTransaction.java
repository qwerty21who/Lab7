import Enums.PaymentStatus;

public class CreditCardTransaction extends Payment {

    private String nameOnCard;

    public CreditCardTransaction(int paymentID, double amount, PaymentStatus status, String nameOnCard) {
        super(paymentID, amount, status);
        this.nameOnCard = nameOnCard;
    }

    public String getNameOnCard() {
        return nameOnCard;
    }

    public void setNameOnCard(String nameOnCard) {
        this.nameOnCard = nameOnCard;
    }
}
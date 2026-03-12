import Enums.PaymentStatus;

public class Payment {

    private int paymentID;
    private double amount;
     PaymentStatus status;

    public Payment(int paymentID, double amount, PaymentStatus status) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.status = status;
    }

    public boolean makeTransaction() {
        return true;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
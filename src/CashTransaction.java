import Enums.PaymentStatus;

public class CashTransaction extends Payment{
    private double cashTendered;

    public CashTransaction(int paymentID, double amount, PaymentStatus status) {
        super(paymentID, amount, status);
    }


    public double getCashTendered() {
        return cashTendered;
    }

    public void setCashTendered(double cashTendered) {
        this.cashTendered = cashTendered;
    }
}

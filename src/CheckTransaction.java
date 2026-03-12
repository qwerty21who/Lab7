public class CheckTransaction extends Payment{
    private String bankName;
    private String checkNUmber;

    public CheckTransaction(double amount) {
        super(amount);
    }

    public String getBankName() {
        return bankName;
    }

    public String getCheckNUmber() {
        return checkNUmber;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setCheckNUmber(String checkNUmber) {
        this.checkNUmber = checkNUmber;
    }
}

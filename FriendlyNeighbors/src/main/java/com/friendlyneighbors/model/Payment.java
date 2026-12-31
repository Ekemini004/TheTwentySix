public class Payment {

    private int paymentId;
    private int agreementId;
    private double amount;

    public Payment(
            int paymentId,
            int agreementId,
            double amount) {

        this.paymentId = paymentId;
        this.agreementId = agreementId;
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getAgreementId() {
        return agreementId;
    }

    public double getAmount() {
        return amount;
    }
}


public class RentAgreement {

    private int agreementId;
    private int tenantId;
    private double totalRent;

    public RentAgreement(
            int agreementId,
            int tenantId,
            double totalRent) {

        this.agreementId = agreementId;
        this.tenantId = tenantId;
        this.totalRent = totalRent;
    }

    public int getAgreementId() {
        return agreementId;
    }

    public int getTenantId() {
        return tenantId;
    }

    public double getTotalRent() {
        return totalRent;
    }
}

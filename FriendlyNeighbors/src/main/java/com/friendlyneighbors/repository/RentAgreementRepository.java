public interface RentAgreementRepository {

    void save(RentAgreement agreement);

    RentAgreement findById(int agreementId);
}

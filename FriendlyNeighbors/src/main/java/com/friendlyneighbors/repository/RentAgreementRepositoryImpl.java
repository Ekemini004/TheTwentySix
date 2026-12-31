import java.util.ArrayList;
import java.util.List;

public class RentAgreementRepositoryImpl
        implements RentAgreementRepository {

    private List<RentAgreement> agreements = new ArrayList<>();

    @Override
    public void save(RentAgreement agreement) {
        agreements.add(agreement);
    }

    @Override
    public RentAgreement findById(int agreementId) {

        for (RentAgreement agreement : agreements) {

            if (agreement.getAgreementId() == agreementId) {
                return agreement;
            }
        }

        return null;
    }
}

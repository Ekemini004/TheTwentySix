import java.util.HashMap;
import java.util.Map;

public class RentAgreementRepositoryImpl
        implements RentAgreementRepository {

    private Map<Integer, RentAgreement> agreements = new HashMap<>();

    @Override
    public void save(RentAgreement agreement) {

        int agreementId = agreement.getAgreementId();

        if (agreements.containsKey(agreementId)) {
            throw new IllegalArgumentException(
                    "Rent agreement ID already exists"
            );
        }

        agreements.put(agreementId, agreement);
    }

    @Override
    public RentAgreement findById(int agreementId) {
        return agreements.get(agreementId);
    }
}

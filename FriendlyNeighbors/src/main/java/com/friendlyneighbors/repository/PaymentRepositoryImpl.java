import java.util.HashMap;
import java.util.Map;

public class PaymentRepositoryImpl implements PaymentRepository {

    private Map<Integer, Payment> payments = new HashMap<>();

    @Override
    public void save(Payment payment) {

        int paymentId = payment.getPaymentId();

        if (payments.containsKey(paymentId)) {
            throw new IllegalArgumentException(
                    "Payment ID already exists"
            );
        }

        payments.put(paymentId, payment);
    }

    @Override
    public Payment findById(int paymentId) {
        return payments.get(paymentId);
    }
}

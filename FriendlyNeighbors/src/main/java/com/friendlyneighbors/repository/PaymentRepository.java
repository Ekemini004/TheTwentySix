public interface PaymentRepository {

    void save(Payment payment);

    Payment findById(int paymentId);
}

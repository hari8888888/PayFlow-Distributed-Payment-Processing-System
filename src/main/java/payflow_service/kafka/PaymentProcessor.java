package payflow_service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import payflow_service.entity.Payment;
import payflow_service.entity.PaymentStatus;
import payflow_service.repository.PaymentRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentProcessor {

    private final PaymentRepository repository;

    public void process(String message) {

        log.info("⚙ Processing: {}", message);

        // FORMAT: PAYMENT_CREATED:12:uuid
        String[] parts = message.split(":");

        Long paymentId = Long.parseLong(parts[1]);
        String transactionId = parts[2];

        Payment payment = repository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(PaymentStatus.PROCESSING);
        repository.save(payment);

        log.info("✅ Processed paymentId={} txnId={}", paymentId, transactionId);
    }
}
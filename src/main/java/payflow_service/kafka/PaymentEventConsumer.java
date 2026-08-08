package payflow_service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import payflow_service.entity.Payment;
import payflow_service.entity.PaymentStatus;
import payflow_service.event.PaymentEvent;
import payflow_service.repository.PaymentRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentEventConsumer {

    private final PaymentRepository repository;

    @KafkaListener(
            topics = "payment-topic",
            groupId = "payment-group"
    )
    public void consumePaymentEvent(
            PaymentEvent event
    ) {

        log.info(
                "RECEIVED {}",
                event
        );

        Long paymentId =
                event.getPaymentId();

        Payment payment =
                repository.findById(paymentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Payment not found"
                                ));

        try {

            payment.setStatus(
                    PaymentStatus.PROCESSING
            );

            repository.save(payment);

            Thread.sleep(2000);

            payment.setStatus(
                    PaymentStatus.SUCCESS
            );

            repository.save(payment);

            log.info(
                    "SUCCESS {}",
                    paymentId
            );

        } catch(Exception e){

            payment.setStatus(
                    PaymentStatus.FAILED
            );

            repository.save(payment);

            log.error(
                    "FAILED",
                    e
            );
        }
    }
}
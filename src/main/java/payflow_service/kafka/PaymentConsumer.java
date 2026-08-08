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
public class PaymentConsumer {

    private final PaymentRepository repository;
    private final PaymentEventProducer producer;

    @KafkaListener(
            topics = "payment-retry",
            groupId = "payment-group"
    )
    public void consumeRetry(
            PaymentEvent event
    ) {

        log.info(
                "RETRY RECEIVED {}",
                event
        );

        Long paymentId =
                event.getPaymentId();

        Payment payment =
                repository.findById(paymentId)
                        .orElseThrow();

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
                    "RETRY SUCCESS {}",
                    paymentId
            );

        } catch (Exception e) {

            payment.setStatus(
                    PaymentStatus.FAILED
            );

            repository.save(payment);

            PaymentEvent retryEvent =
                    PaymentEvent.builder()
                            .paymentId(
                                    payment.getId()
                            )
                            .transactionId(
                                    payment.getTransactionId()
                            )
                            .amount(
                                    payment.getAmount()
                            )
                            .status(
                                    PaymentStatus.FAILED
                            )
                            .build();

            producer.sendRetryEvent(
                    retryEvent
            );

            log.error(
                    "Retry failed",
                    e
            );
        }
    }
}
package payflow_service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import payflow_service.event.PaymentEvent;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentEventProducer {

    private static final String PAYMENT_TOPIC = "payment-topic";
    private static final String RETRY_TOPIC = "payment-retry";
    private static final String DLQ_TOPIC = "payment-dlq";

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void sendPaymentEvent(
            PaymentEvent event
    ) {

        kafkaTemplate.send(
                PAYMENT_TOPIC,
                event
        );

        log.info(
                "PAYMENT EVENT: {}",
                event
        );
    }

    public void sendRetryEvent(
            PaymentEvent event
    ) {

        kafkaTemplate.send(
                RETRY_TOPIC,
                event
        );

        log.info(
                "RETRY EVENT: {}",
                event
        );
    }

    public void sendToDLQ(
            PaymentEvent event
    ) {

        kafkaTemplate.send(
                DLQ_TOPIC,
                event
        );

        log.info(
                "DLQ EVENT: {}",
                event
        );
    }
}
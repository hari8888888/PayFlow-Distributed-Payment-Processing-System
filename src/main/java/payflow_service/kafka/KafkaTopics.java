package payflow_service.kafka;

public class KafkaTopics {
    public static final String PAYMENT_TOPIC = "payment-topic";
    public static final String RETRY_TOPIC = "payment-retry-topic";
    public static final String DLQ_TOPIC = "payment-dlq";

    public static final int MAX_RETRY = 3;
}

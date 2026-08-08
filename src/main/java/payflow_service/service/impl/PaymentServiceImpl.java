package payflow_service.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import payflow_service.dto.PaymentRequestDTO;
import payflow_service.dto.PaymentResponseDTO;
import payflow_service.entity.Payment;
import payflow_service.entity.PaymentStatus;
import payflow_service.event.PaymentEvent;
import payflow_service.exception.PaymentNotFoundException;
import payflow_service.kafka.PaymentEventProducer;
import payflow_service.repository.PaymentRepository;
import payflow_service.service.PaymentService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;
    private final PaymentEventProducer eventProducer;

    @Override
    public PaymentResponseDTO createPayment(
            PaymentRequestDTO request
    ) {

        Payment payment =
                Payment.builder()
                        .senderAccount(
                                request.getSenderAccount()
                        )
                        .receiverAccount(
                                request.getReceiverAccount()
                        )
                        .amount(
                                request.getAmount()
                        )
                        .currency(
                                request.getCurrency()
                        )
                        .status(
                                PaymentStatus.INITIATED
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .build();

        Payment saved =
                repository.save(payment);

        String transactionId =
                UUID.randomUUID()
                        .toString();

        saved.setTransactionId(
                transactionId
        );

        saved =
                repository.save(saved);

        log.info(
                "Payment INITIATED id={} txnId={}",
                saved.getId(),
                transactionId
        );

        PaymentEvent event =
                PaymentEvent.builder()
                        .paymentId(
                                saved.getId()
                        )
                        .transactionId(
                                transactionId
                        )
                        .amount(
                                saved.getAmount()
                        )
                        .status(
                                saved.getStatus()
                        )
                        .build();

        eventProducer.sendPaymentEvent(
                event
        );

        return mapToDTO(saved);
    }

    @Override
    @Cacheable(
            value="payments",
            key="#id"
    )
    public PaymentResponseDTO getPaymentById(
            Long id
    ) {

        Payment payment =
                repository.findById(id)
                        .orElseThrow(() ->
                                new PaymentNotFoundException(
                                        "Payment not found with id: " + id
                                )
                        );

        return mapToDTO(payment);
    }

    @Override
    public List<PaymentResponseDTO>
    getAllPayments() {

        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private PaymentResponseDTO
    mapToDTO(Payment payment){

        return PaymentResponseDTO
                .builder()
                .id(payment.getId())
                .amount(payment.getAmount())
                .status(payment.getStatus().name())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
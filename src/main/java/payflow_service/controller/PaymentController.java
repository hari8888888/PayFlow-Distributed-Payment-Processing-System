package payflow_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import payflow_service.dto.PaymentRequestDTO;
import payflow_service.dto.PaymentResponseDTO;
import payflow_service.idempotency.IdempotencyService;
import payflow_service.service.PaymentService;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;
    private final IdempotencyService idempotencyService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public PaymentResponseDTO createPayment(
            @RequestHeader("Idempotency-Key") String key,
            @Valid @RequestBody PaymentRequestDTO request) {

        if (idempotencyService.isDuplicate(key)) {
            throw new RuntimeException("Duplicate Payment Request");
        }

        PaymentResponseDTO response = paymentService.createPayment(request);

        idempotencyService.save(key);

        return response;
    }

    @GetMapping("/{id}")
    public PaymentResponseDTO getPayment(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @GetMapping
    public List<PaymentResponseDTO> getAllPayments() {
        return paymentService.getAllPayments();
    }
}
package payflow_service.service;

import payflow_service.dto.PaymentRequestDTO;
import payflow_service.dto.PaymentResponseDTO;

import java.util.List;

public interface PaymentService {


    PaymentResponseDTO createPayment(PaymentRequestDTO request);

    PaymentResponseDTO getPaymentById(Long id);

    List<PaymentResponseDTO> getAllPayments();
}

package payflow_service.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
public class PaymentResponseDTO {
    private Long id;
    private String status;
    private Double amount;
    private LocalDateTime createdAt;
}

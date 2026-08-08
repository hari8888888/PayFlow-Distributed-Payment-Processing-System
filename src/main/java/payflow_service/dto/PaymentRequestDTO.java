package payflow_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
public class PaymentRequestDTO {
    @NotNull
    private String senderAccount;

    @NotNull
    private String receiverAccount;

    @Min(1)
    private Double amount;
    private String currency;
}

package payflow_service.Audit.Service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import payflow_service.Audit.Entity.PaymentAudit;
import payflow_service.Audit.Repository.PaymentAuditRepository;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {

    private final PaymentAuditRepository repository;

    public void log(String txnId, String oldStatus, String newStatus, String action) {

        PaymentAudit audit = new PaymentAudit();
        audit.setTransactionId(txnId);
        audit.setOldStatus(oldStatus);
        audit.setNewStatus(newStatus);
        audit.setAction(action);
        audit.setTimestamp(Instant.now());

        repository.save(audit);

        log.info("Audit called");
    }
}

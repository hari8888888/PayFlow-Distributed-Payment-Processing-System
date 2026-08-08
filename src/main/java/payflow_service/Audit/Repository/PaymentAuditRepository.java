package payflow_service.Audit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import payflow_service.Audit.Entity.PaymentAudit;

public interface PaymentAuditRepository
        extends JpaRepository<PaymentAudit, Long> {


}

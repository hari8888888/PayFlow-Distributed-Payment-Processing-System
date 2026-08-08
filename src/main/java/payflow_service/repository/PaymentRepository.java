package payflow_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import payflow_service.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
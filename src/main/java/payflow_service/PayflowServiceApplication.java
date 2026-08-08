package payflow_service;

import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.kafka.annotation.EnableKafka;
import payflow_service.service.PaymentService;

import java.util.logging.Logger;
@EntityScan
@EnableCaching
@EnableKafka
@SpringBootApplication
public class PayflowServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(PayflowServiceApplication.class, args);
	}

}

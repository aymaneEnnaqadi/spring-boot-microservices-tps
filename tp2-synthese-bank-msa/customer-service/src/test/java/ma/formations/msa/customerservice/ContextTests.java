package ma.formations.msa.customerservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** Le contexte demarre seul, sans Config Server ni Eureka. */
@SpringBootTest(properties = {"spring.cloud.config.enabled=false", "eureka.client.enabled=false", "customer.service.default.location=x", "customer.service.default.language=x", "customer.service.default.currency=x"})
class ContextTests {
    @Test
    void contextLoads() {
    }
}

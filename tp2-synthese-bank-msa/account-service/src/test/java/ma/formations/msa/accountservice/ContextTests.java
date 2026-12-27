package ma.formations.msa.accountservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** Le contexte demarre seul, sans Config Server ni Eureka. */
@SpringBootTest(properties = {"spring.cloud.config.enabled=false", "eureka.client.enabled=false", "app.init.max-retries=0"})
class ContextTests {
    @Test
    void contextLoads() {
    }
}

package ma.formations.msa.configservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** Le contexte demarre seul, sans Config Server ni Eureka. */
@SpringBootTest(properties = {"eureka.client.enabled=false"})
class ContextTests {
    @Test
    void contextLoads() {
    }
}

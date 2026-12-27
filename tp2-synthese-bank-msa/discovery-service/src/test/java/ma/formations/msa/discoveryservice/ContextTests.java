package ma.formations.msa.discoveryservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** Le contexte demarre seul, sans Config Server ni Eureka. */
@SpringBootTest(properties = {"spring.main.banner-mode=off"})
class ContextTests {
    @Test
    void contextLoads() {
    }
}

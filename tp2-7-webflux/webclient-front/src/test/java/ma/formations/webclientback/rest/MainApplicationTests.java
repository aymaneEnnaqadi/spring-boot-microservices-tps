package ma.formations.webclientback.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
@AutoConfigureWebTestClient
class MainApplicationTests {
    @Autowired
    private WebTestClient client;

    @Test
    void addFormIsRendered() {
        client.get().uri("/add").exchange().expectStatus().isOk();
    }
}

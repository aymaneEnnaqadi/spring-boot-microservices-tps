package ma.formations.webclientback.rest;

import ma.formations.webclientback.rest.dtos.EmpDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
@AutoConfigureWebTestClient
class EmpControllerTests {
    @Autowired
    private WebTestClient client;

    @Test
    void crudEmployee() {
        EmpDto created = client.post().uri("/employees")
                .bodyValue(EmpDto.builder().name("EMPLOYEE_1").fonction("FONCTION_1").salaire(10000d).build())
                .exchange().expectStatus().isOk()
                .expectBody(EmpDto.class).returnResult().getResponseBody();

        client.put().uri("/employees/{id}", created.getId())
                .bodyValue(EmpDto.builder().name("EMPLOYEE_1").fonction("NEW_FONCTION").salaire(15000d).build())
                .exchange().expectBody().jsonPath("$.fonction").isEqualTo("NEW_FONCTION");

        client.get().uri("/employees/salaire?min=8000&max=25000")
                .exchange().expectBodyList(EmpDto.class).hasSize(1);

        client.delete().uri("/employees/{id}", created.getId()).exchange().expectStatus().isNoContent();
        client.get().uri("/employees/{id}", created.getId()).exchange().expectBody().isEmpty();
    }
}

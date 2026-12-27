package ma.formations.multiconnector;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {"spring.grpc.server.port=0", "spring.datasource.url=jdbc:h2:mem:rest-tests"})
@AutoConfigureMockMvc
class RestConnectorTests {
    @Autowired
    private MockMvc mvc;

    @Test
    void returnsCustomerByIdentity() throws Exception {
        mvc.perform(get("/api/rest/customer").param("identity", "A100"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.username").value("user1"));
    }

    @Test
    void unknownCustomerIsABusinessError() throws Exception {
        mvc.perform(get("/api/rest/customer").param("identity", "NOPE"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Functional errors"));
    }
}

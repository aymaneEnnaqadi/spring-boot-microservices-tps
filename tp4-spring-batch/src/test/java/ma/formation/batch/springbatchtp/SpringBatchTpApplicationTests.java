package ma.formation.batch.springbatchtp;

import ma.formation.batch.springbatchtp.dao.ClientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;

import static org.assertj.core.api.Assertions.assertThat;

/** Le job s'execute au demarrage du contexte. */
@SpringBootTest
class SpringBatchTpApplicationTests {
    @Autowired
    private ClientRepository clientRepository;

    @Test
    void clientsAreImportedAndReportIsGenerated() {
        assertThat(clientRepository.findAll()).hasSize(3)
                .allSatisfy(c -> assertThat(c.getNom()).isUpperCase());
        assertThat(new File("rapport-clients.pdf")).isNotEmpty();
    }
}

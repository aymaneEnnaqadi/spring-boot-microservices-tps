package ma.formation.jms.kafkabroker;

import ma.formation.jms.kafkabroker.model.Commande;
import ma.formation.jms.kafkabroker.producer.CommandeProducer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.kafka.test.context.EmbeddedKafka;

import static org.assertj.core.api.Assertions.assertThat;

/** Utilise un broker Kafka embarque : Docker n'est pas necessaire pour ce test. */
@SpringBootTest(properties = "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}")
@EmbeddedKafka(partitions = 3)
@ExtendWith(OutputCaptureExtension.class)
class KafkaBrokerApplicationTests {
    @Autowired
    private CommandeProducer producer;

    @Test
    void stockAndMailBothReceiveTheOrder(CapturedOutput output) throws InterruptedException {
        producer.envoyerCommande(new Commande("1", "PC Portable", 10));
        for (int i = 0; i < 200 && !(output.getOut().contains("Mail envoyé") && output.getOut().contains("Serveur Stock")); i++) {
            Thread.sleep(100);
        }
        assertThat(output.getOut()).contains("Mail envoyé pour : PC Portable").containsPattern("Serveur Stock [12]: PC Portable");
    }
}

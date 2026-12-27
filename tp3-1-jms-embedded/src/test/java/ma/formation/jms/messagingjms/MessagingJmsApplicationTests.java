package ma.formation.jms.messagingjms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class MessagingJmsApplicationTests {
    @Test
    void emailIsReceived(CapturedOutput output) throws InterruptedException {
        for (int i = 0; i < 50 && !output.getOut().contains("message reçu"); i++) {
            Thread.sleep(100);
        }
        assertThat(output.getOut()).contains("message reçu: <Email(to=info@example.com");
    }
}

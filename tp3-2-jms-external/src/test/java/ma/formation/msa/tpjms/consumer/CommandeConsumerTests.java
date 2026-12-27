package ma.formation.msa.tpjms.consumer;

import ma.formation.msa.tpjms.model.Commande;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Sans broker : seule la regle metier est verifiee. */
class CommandeConsumerTests {
    private final CommandeConsumer consumer = new CommandeConsumer();

    @Test
    void acceptsPositiveAmount() {
        assertThatCode(() -> consumer.recevoirCommande(new Commande("1", "Alice", BigDecimal.TEN)))
                .doesNotThrowAnyException();
    }

    @Test
    void rejectsNegativeAmount() {
        assertThatThrownBy(() -> consumer.recevoirCommande(new Commande("2", "Bob", new BigDecimal("-5"))))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

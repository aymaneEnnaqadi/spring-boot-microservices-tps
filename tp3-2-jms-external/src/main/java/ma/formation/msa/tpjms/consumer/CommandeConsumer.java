package ma.formation.msa.tpjms.consumer;

import ma.formation.msa.tpjms.model.Commande;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

/**
 * Difference avec le PDF : le second listener recevoirCommande(Message) sur la meme queue est retire.
 * Il volait une partie des messages au premier, donc certaines commandes n'etaient jamais traitees.
 */
@Component
public class CommandeConsumer {
    private static final Logger log = LoggerFactory.getLogger(CommandeConsumer.class);

    /** QUEUE : avec 2 instances de l'application, chaque commande est traitee par UNE seule. */
    @JmsListener(destination = "${app.queue.commandes}")
    public void recevoirCommande(Commande commande) {
        log.info("⬅ Commande reçue : {}", commande);
        // Erreur metier simulee pour montrer la relivraison
        if (commande.getMontant().signum() < 0) {
            throw new IllegalArgumentException("Montant négatif interdit : " + commande.getId());
        }
        log.info("✅ Commande {} traitée pour {}", commande.getId(), commande.getClient());
    }

    /** TOPIC : les deux abonnes recoivent CHACUN une copie. */
    @JmsListener(destination = "${app.topic.notifications}", containerFactory = "topicListenerFactory")
    public void abonneEmail(String message) {
        log.info("📧 [Abonné Email] a reçu : {}", message);
    }

    @JmsListener(destination = "${app.topic.notifications}", containerFactory = "topicListenerFactory")
    public void abonneSms(String message) {
        log.info("📱 [Abonné SMS] a reçu : {}", message);
    }
}

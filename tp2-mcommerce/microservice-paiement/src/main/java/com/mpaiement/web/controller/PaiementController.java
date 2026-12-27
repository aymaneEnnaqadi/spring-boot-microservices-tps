package com.mpaiement.web.controller;

import com.mpaiement.beans.CommandeBean;
import com.mpaiement.dao.PaiementDao;
import com.mpaiement.model.Paiement;
import com.mpaiement.proxies.MicroserviceCommandeProxy;
import com.mpaiement.web.exceptions.PaiementExistantException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementDao paiementDao;
    private final MicroserviceCommandeProxy microserviceCommandeProxy;

    // Step (5): clientui asks for a payment
    // @Transactional: if the call to microservice-commandes fails, the saved payment is rolled back
    @Transactional
    @PostMapping("/paiement")
    public ResponseEntity<Paiement> payerUneCommande(@RequestBody Paiement paiement) {
        if (paiementDao.findByIdCommande(paiement.getIdCommande()) != null)
            throw new PaiementExistantException("Cette commande est déjà payée");

        Paiement nouveauPaiement = paiementDao.save(paiement);

        // Step (6): this microservice calls microservice-commandes through Feign
        CommandeBean commande = microserviceCommandeProxy.recupererUneCommande(paiement.getIdCommande());
        commande.setCommandePayee(true);
        microserviceCommandeProxy.updateCommande(commande);

        // Step (7): 201 CREATED tells clientui the payment is accepted
        return new ResponseEntity<>(nouveauPaiement, HttpStatus.CREATED);
    }

    @GetMapping("/paiement")
    public List<Paiement> listeDesPaiements() {
        return paiementDao.findAll();
    }
}

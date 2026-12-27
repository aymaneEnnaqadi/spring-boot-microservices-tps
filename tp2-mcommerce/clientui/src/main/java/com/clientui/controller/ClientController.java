package com.clientui.controller;

import com.clientui.beans.CommandeBean;
import com.clientui.beans.PaiementBean;
import com.clientui.beans.ProductBean;
import com.clientui.proxies.MicroserviceCommandeProxy;
import com.clientui.proxies.MicroservicePaiementProxy;
import com.clientui.proxies.MicroserviceProduitsProxy;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Controller
@RequiredArgsConstructor
public class ClientController {

    private final MicroserviceProduitsProxy produitsProxy;
    private final MicroserviceCommandeProxy commandesProxy;
    private final MicroservicePaiementProxy paiementProxy;

    // Step (1): product list -> Accueil.html
    @RequestMapping("/")
    public String accueil(Model model) {
        List<ProductBean> produits = produitsProxy.listeDesProduits();
        model.addAttribute("produits", produits);
        return "Accueil";
    }

    // Step (2): one product's details -> FicheProduit.html
    @RequestMapping("/details-produit/{id}")
    public String ficheProduit(@PathVariable int id, Model model) {
        ProductBean produit = produitsProxy.recupererUnProduit(id);
        model.addAttribute("produit", produit);
        return "FicheProduit";
    }

    // Steps (3) and (4): create the order in microservice-commandes, get it back with its id
    @RequestMapping("/commander-produit/{idProduit}/{montant}")
    public String passerCommande(@PathVariable int idProduit, @PathVariable Double montant, Model model) {
        CommandeBean commande = new CommandeBean();
        commande.setProductId(idProduit);
        commande.setQuantite(1);
        commande.setDateCommande(new Date());

        CommandeBean commandeAjoutee = commandesProxy.ajouterCommande(commande);

        model.addAttribute("commande", commandeAjoutee);
        model.addAttribute("montant", montant);
        return "Paiement";
    }

    // Steps (5) and (7): ask microservice-paiement to pay; 201 CREATED = accepted
    @RequestMapping("/payer-commande/{idCommande}/{montantCommande}")
    public String payerCommande(@PathVariable int idCommande, @PathVariable Double montantCommande, Model model) {
        PaiementBean paiementAExecuter = new PaiementBean();
        paiementAExecuter.setIdCommande(idCommande);
        paiementAExecuter.setMontant(montantCommande);
        paiementAExecuter.setNumeroCarte(numcarte()); // random number to simulate a card

        boolean paiementAccepte;
        try {
            ResponseEntity<PaiementBean> paiement = paiementProxy.payerUneCommande(paiementAExecuter);
            paiementAccepte = paiement.getStatusCode() == HttpStatus.CREATED;
        } catch (FeignException e) {
            // Feign throws on 4xx/5xx, e.g. 409 when the order is already paid
            paiementAccepte = false;
        }

        model.addAttribute("paiementOk", paiementAccepte);
        return "confirmation";
    }

    // 16 random digits to vaguely simulate a credit card
    private Long numcarte() {
        return ThreadLocalRandom.current().nextLong(1000000000000000L, 9000000000000000L);
    }
}

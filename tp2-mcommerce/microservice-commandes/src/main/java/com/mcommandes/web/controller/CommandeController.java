package com.mcommandes.web.controller;

import com.mcommandes.dao.CommandesDao;
import com.mcommandes.model.Commande;
import com.mcommandes.web.exceptions.CommandeNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommandeController {

    private final CommandesDao commandesDao;

    // Step (3)+(4): clientui places an order and gets it back with its new id
    @PostMapping("/commandes")
    public ResponseEntity<Commande> ajouterCommande(@RequestBody Commande commande) {
        Commande nouvelleCommande = commandesDao.save(commande);
        return new ResponseEntity<>(nouvelleCommande, HttpStatus.CREATED);
    }

    @GetMapping("/commandes")
    public List<Commande> listeDesCommandes() {
        return commandesDao.findAll();
    }

    // Used by microservice-paiement before marking the order as paid
    @GetMapping("/commandes/{id}")
    public Commande recupererUneCommande(@PathVariable("id") int id) {
        return commandesDao.findById(id)
                .orElseThrow(() -> new CommandeNotFoundException("Cette commande n'existe pas : " + id));
    }

    // Step (6): microservice-paiement sends the order back with commandePayee = true
    @PutMapping("/commandes")
    public Commande updateCommande(@RequestBody Commande commande) {
        recupererUneCommande(commande.getId()); // 404 if unknown
        return commandesDao.save(commande);
    }
}

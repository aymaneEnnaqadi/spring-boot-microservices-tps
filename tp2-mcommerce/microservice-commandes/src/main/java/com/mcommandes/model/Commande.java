package com.mcommandes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commande {
    @Id
    @GeneratedValue
    private int id;
    private Integer productId;
    private Date dateCommande;
    private Integer quantite;
    private Boolean commandePayee = false; // set to true by microservice-paiement
}

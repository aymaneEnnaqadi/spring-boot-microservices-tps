package com.mpaiement.beans;

import lombok.Data;

import java.util.Date;

// Local copy of microservice-commandes' Commande: Feign fills it from JSON
@Data
public class CommandeBean {
    private int id;
    private Integer productId;
    private Date dateCommande;
    private Integer quantite;
    private Boolean commandePayee;
}

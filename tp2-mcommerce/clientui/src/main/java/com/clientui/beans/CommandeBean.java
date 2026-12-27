package com.clientui.beans;

import lombok.Data;

import java.util.Date;

// Same fields as Commande in microservice-commandes
@Data
public class CommandeBean {
    private int id;
    private Integer productId;
    private Date dateCommande;
    private Integer quantite;
    private Boolean commandePayee;
}

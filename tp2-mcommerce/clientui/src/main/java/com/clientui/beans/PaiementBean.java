package com.clientui.beans;

import lombok.Data;

// Same fields as Paiement in microservice-paiement
@Data
public class PaiementBean {
    private int id;
    private Integer idCommande;
    private Double montant;
    private Long numeroCarte;
}

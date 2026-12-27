package com.clientui.beans;

import lombok.Data;

// Same fields as Product in microservice-produits
@Data
public class ProductBean {
    private int id;
    private String titre;
    private String description;
    private String image;
    private Double prix;
}

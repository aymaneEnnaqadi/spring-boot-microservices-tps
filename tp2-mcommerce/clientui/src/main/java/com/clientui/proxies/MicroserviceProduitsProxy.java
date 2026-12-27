package com.clientui.proxies;

import com.clientui.beans.ProductBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

// PDF: @FeignClient(name = "microservice-produits", url = "localhost:9001")
// Here: no url, so Feign asks Eureka and load-balances over the 9001 and 9011 instances
@FeignClient(name = "microservice-produits")
public interface MicroserviceProduitsProxy {

    // Same signature as ProductController.listeDesProduits() in microservice-produits
    @GetMapping("/Produits")
    List<ProductBean> listeDesProduits();

    // @PathVariable("id"): Feign needs the name written out
    @GetMapping("/Produits/{id}")
    ProductBean recupererUnProduit(@PathVariable("id") int id);
}

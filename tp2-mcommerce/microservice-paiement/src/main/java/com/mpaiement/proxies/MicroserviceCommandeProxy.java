package com.mpaiement.proxies;

import com.mpaiement.beans.CommandeBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

// No url: Feign asks Eureka where "microservice-commandes" runs
@FeignClient(name = "microservice-commandes")
public interface MicroserviceCommandeProxy {

    @GetMapping("/commandes/{id}")
    CommandeBean recupererUneCommande(@PathVariable("id") int id);

    @PutMapping("/commandes")
    CommandeBean updateCommande(@RequestBody CommandeBean commande);
}

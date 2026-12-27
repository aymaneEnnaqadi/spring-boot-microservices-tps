package com.clientui.proxies;

import com.clientui.beans.CommandeBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "microservice-commandes")
public interface MicroserviceCommandeProxy {

    @PostMapping("/commandes")
    CommandeBean ajouterCommande(@RequestBody CommandeBean commande);
}

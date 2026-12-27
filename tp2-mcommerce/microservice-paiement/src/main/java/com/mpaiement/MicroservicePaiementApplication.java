package com.mpaiement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients("com.mpaiement") // scans this package for @FeignClient interfaces
public class MicroservicePaiementApplication {
    public static void main(String[] args) {
        SpringApplication.run(MicroservicePaiementApplication.class, args);
    }
}

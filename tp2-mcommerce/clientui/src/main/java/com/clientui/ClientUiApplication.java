package com.clientui;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients("com.clientui") // Spring generates an implementation for every @FeignClient interface here
public class ClientUiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientUiApplication.class, args);
    }
}

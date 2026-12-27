package ma.formations.msa.accountservice;

import ma.formations.msa.accountservice.clients.CustomerRestClient;
import ma.formations.msa.accountservice.entities.AccountType;
import ma.formations.msa.accountservice.entities.BankAccount;
import ma.formations.msa.accountservice.entities.Customer;
import ma.formations.msa.accountservice.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AccountServiceApplication {
    private static final long RETRY_DELAY_MS = 3000;

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    /**
     * Cree deux comptes par client.
     * Eureka garde sa liste en cache jusqu'a 30 s : on reessaie tant que customer-service n'est pas visible.
     */
    @Bean
    CommandLineRunner start(AccountRepository accountRepository, CustomerRestClient customerRestClient,
                            @Value("${app.init.max-retries:20}") int maxRetries) {
        return args -> {
            List<Customer> customers = customerRestClient.getAllCustomers();
            for (int i = 0; customers.isEmpty() && i < maxRetries; i++) {
                Thread.sleep(RETRY_DELAY_MS);
                customers = customerRestClient.getAllCustomers();
            }
            customers.forEach(customer -> {
                for (AccountType accountType : AccountType.values()) {
                    accountRepository.save(BankAccount.builder()
                            .id(UUID.randomUUID().toString())
                            .balance(Math.random() * 80000)
                            .createdAt(LocalDate.now())
                            .type(accountType)
                            .currency("MAD")
                            .customerId(customer.getId())
                            .build());
                }
            });
        };
    }
}

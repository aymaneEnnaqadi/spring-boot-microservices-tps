package ma.formations.msa.accountservice.clients;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import ma.formations.msa.accountservice.entities.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/** Si customer-service ne repond pas, Resilience4J appelle la methode de repli. */
@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerRestClient {
    Logger log = LoggerFactory.getLogger(CustomerRestClient.class);

    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getDefaultCustomer")
    Customer getCustomerById(@PathVariable Long id);

    @GetMapping("/customers")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getDefaultCustomers")
    List<Customer> getAllCustomers();

    default Customer getDefaultCustomer(Long id, Exception e) {
        log.warn("customer-service indisponible, client par defaut : {}", e.toString());
        return Customer.builder()
                .id(id)
                .firstName("Source not available")
                .lastName("Source not available")
                .build();
    }

    default List<Customer> getDefaultCustomers(Exception e) {
        log.warn("customer-service indisponible, liste vide : {}", e.toString());
        return List.of();
    }
}

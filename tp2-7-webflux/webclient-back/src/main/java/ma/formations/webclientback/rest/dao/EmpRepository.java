package ma.formations.webclientback.rest.dao;

import ma.formations.webclientback.rest.model.Emp;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface EmpRepository extends ReactiveCrudRepository<Emp, Long> {
    Flux<Emp> findByNameContaining(String name);

    Flux<Emp> findBySalaireBetween(Double min, Double max);
}

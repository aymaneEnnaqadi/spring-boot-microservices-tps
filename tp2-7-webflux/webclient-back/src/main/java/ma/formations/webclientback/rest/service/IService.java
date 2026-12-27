package ma.formations.webclientback.rest.service;

import ma.formations.webclientback.rest.dtos.EmpDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IService {
    Flux<EmpDto> findAll();

    Flux<EmpDto> findByNameContaining(String name);

    Mono<EmpDto> findById(Long id);

    Mono<EmpDto> save(EmpDto dto);

    Mono<EmpDto> update(Long id, EmpDto dto);

    Mono<Void> deleteById(Long id);

    Mono<Void> deleteAll();

    Flux<EmpDto> findBySalaireBetween(Double min, Double max);
}

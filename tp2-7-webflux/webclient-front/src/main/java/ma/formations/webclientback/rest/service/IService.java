package ma.formations.webclientback.rest.service;

import ma.formations.webclientback.rest.domaine.EmpVo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IService {
    Flux<EmpVo> getAllEmployees();

    Mono<EmpVo> getEmployeeById(Long id);

    Mono<EmpVo> createEmployee(EmpVo vo);

    Mono<EmpVo> updateEmployee(Long id, EmpVo vo);

    Mono<Void> deleteEmployee(Long id);
}

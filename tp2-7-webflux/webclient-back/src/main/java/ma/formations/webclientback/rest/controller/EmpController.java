package ma.formations.webclientback.rest.controller;

import lombok.AllArgsConstructor;
import ma.formations.webclientback.rest.dtos.EmpDto;
import ma.formations.webclientback.rest.service.IService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@AllArgsConstructor
public class EmpController {
    private final IService service;

    @GetMapping("/employees/{id}")
    Mono<EmpDto> getEmployee(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping(value = "/employees", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    Flux<EmpDto> getEmployees() {
        return service.findAll().delayElements(Duration.ofSeconds(1L));
    }

    @PostMapping("/employees")
    Mono<EmpDto> createEmployee(@RequestBody EmpDto dto) {
        return service.save(dto);
    }

    @PutMapping("/employees/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<EmpDto> updateEmployee(@PathVariable Long id, @RequestBody EmpDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/employees/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteEmployee(@PathVariable Long id) {
        return service.deleteById(id);
    }

    @DeleteMapping("/employees")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteAllEmployees() {
        return service.deleteAll();
    }

    @GetMapping("/employees/salaire")
    public Flux<EmpDto> getEmployeesBySalaireBetween(@RequestParam Double min, @RequestParam Double max) {
        return service.findBySalaireBetween(min, max);
    }
}

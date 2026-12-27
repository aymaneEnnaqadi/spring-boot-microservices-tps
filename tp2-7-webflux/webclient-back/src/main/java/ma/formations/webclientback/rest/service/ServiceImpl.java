package ma.formations.webclientback.rest.service;

import lombok.AllArgsConstructor;
import ma.formations.webclientback.rest.dao.EmpRepository;
import ma.formations.webclientback.rest.dtos.EmpDto;
import ma.formations.webclientback.rest.model.Emp;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class ServiceImpl implements IService {
    private final EmpRepository empRepository;
    private final ModelMapper modelMapper;

    @Override
    public Flux<EmpDto> findAll() {
        return empRepository.findAll().map(this::toDto);
    }

    @Override
    public Flux<EmpDto> findByNameContaining(String name) {
        return empRepository.findByNameContaining(name).map(this::toDto);
    }

    @Override
    public Mono<EmpDto> findById(Long id) {
        return empRepository.findById(id).map(this::toDto);
    }

    @Override
    @Transactional
    public Mono<EmpDto> save(EmpDto dto) {
        return empRepository.save(modelMapper.map(dto, Emp.class)).map(this::toDto);
    }

    /** Un Mono vide est renvoye si l'employe n'existe pas. */
    @Override
    @Transactional
    public Mono<EmpDto> update(Long id, EmpDto dto) {
        return empRepository.findById(id).flatMap(existing -> {
            dto.setId(id);
            return empRepository.save(modelMapper.map(dto, Emp.class)).map(this::toDto);
        });
    }

    @Override
    @Transactional
    public Mono<Void> deleteById(Long id) {
        return empRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Mono<Void> deleteAll() {
        return empRepository.deleteAll();
    }

    @Override
    public Flux<EmpDto> findBySalaireBetween(Double min, Double max) {
        return empRepository.findBySalaireBetween(min, max).map(this::toDto);
    }

    private EmpDto toDto(Emp bo) {
        return modelMapper.map(bo, EmpDto.class);
    }
}

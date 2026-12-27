package ma.formations.spring.rest.service;

import lombok.AllArgsConstructor;
import ma.formations.spring.rest.dao.EmpRepository;
import ma.formations.spring.rest.domaine.EmpVo;
import ma.formations.spring.rest.service.modele.Emp;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceImpl implements IService {
    private EmpRepository empRepository;
    private ModelMapper modelMapper;

    // Entity -> VO for every element of a list
    private List<EmpVo> toVo(List<Emp> list) {
        return list.stream().map(bo -> modelMapper.map(bo, EmpVo.class)).toList();
    }

    @Override
    public List<EmpVo> findEmployeesByName(String name) {
        return toVo(empRepository.findByFirstName(name));
    }

    @Override
    public List<EmpVo> getEmployees() {
        return toVo(empRepository.findAll());
    }

    @Transactional
    @Override
    public void save(EmpVo vo) {
        // id == null -> INSERT, id exists -> UPDATE
        empRepository.save(modelMapper.map(vo, Emp.class));
    }

    @Override
    public EmpVo getEmpById(Long id) {
        // PDF uses getOne(id): deprecated, and returns a lazy proxy that fails outside a transaction
        return empRepository.findById(id)
                .map(bo -> modelMapper.map(bo, EmpVo.class))
                .orElse(null);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        empRepository.deleteById(id);
    }

    @Override
    public List<EmpVo> findBySalary(Double salary) {
        return toVo(empRepository.findBySalaire(salary));
    }

    @Override
    public List<EmpVo> findByFonction(String fonction) {
        return toVo(empRepository.findByFonction(fonction));
    }

    @Override
    public List<EmpVo> findBySalaryAndFonction(Double salary, String fonction) {
        return toVo(empRepository.findBySalaireAndFonction(salary, fonction));
    }

    @Override
    public EmpVo getEmpHavaingMaxSalary() {
        return modelMapper.map(empRepository.getEmpHavaingMaxSalary(), EmpVo.class);
    }

    @Override
    public List<EmpVo> findAll(int pageId, int size) {
        Page<Emp> result = empRepository.findAll(PageRequest.of(pageId, size, Sort.by("salaire")));
        return toVo(result.getContent());
    }

    @Override
    public List<EmpVo> sortBy(String... fieldNames) {
        // PDF version mapped the Sort object itself to EmpVo (never reads the database).
        // Correct version: ask the repository for all rows, sorted.
        return toVo(empRepository.findAll(Sort.by(fieldNames)));
    }

    @Transactional
    @Override
    public void deleteAll() {
        empRepository.deleteAll();
    }
}

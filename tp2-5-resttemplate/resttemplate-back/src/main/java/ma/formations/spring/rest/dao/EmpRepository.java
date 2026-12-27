package ma.formations.spring.rest.dao;

import ma.formations.spring.rest.service.modele.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmpRepository extends JpaRepository<Emp, Long> {
    // Spring Data writes the SQL from the method name
    List<Emp> findBySalaire(Double salary);

    List<Emp> findByFonction(String designation);

    List<Emp> findBySalaireAndFonction(Double salary, String fonction);

    List<Emp> findByFirstName(String name);

    // Custom JPQL query
    @Query("SELECT e From Emp e where e.salaire=(select MAX(ee.salaire) as salaire FROM Emp ee)")
    Emp getEmpHavaingMaxSalary();
}

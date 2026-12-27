package ma.formations.webclientback.rest.controller;

import lombok.AllArgsConstructor;
import ma.formations.webclientback.rest.domaine.EmpVo;
import ma.formations.webclientback.rest.service.IService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;
import reactor.core.publisher.Mono;

/**
 * Difference avec le PDF : les ecritures renvoient un Mono au lieu d'appeler subscribe().
 * La redirection attend ainsi la fin de l'operation, et la liste affichee est toujours a jour.
 */
@Controller
@AllArgsConstructor
public class EmpController {
    private static final String REDIRECT = "redirect:/";
    private final IService service;

    @GetMapping("/")
    public String showWelcomeFile(Model m) {
        // mode "data driven" : la page est envoyee au navigateur employe par employe
        m.addAttribute("employees", new ReactiveDataDriverContextVariable(service.getAllEmployees(), 1));
        return "index";
    }

    @GetMapping("/add")
    public String showAddForm(Model m) {
        m.addAttribute("emp", new EmpVo());
        return "add";
    }

    @PostMapping("/create")
    public Mono<String> addEmployee(EmpVo emp) {
        return service.createEmployee(emp).thenReturn(REDIRECT);
    }

    @GetMapping("/edit/{id}")
    public Mono<String> showUpdateForm(@PathVariable Long id, Model m) {
        return service.getEmployeeById(id)
                .doOnNext(emp -> m.addAttribute("emp", emp))
                .map(emp -> "edit")
                .defaultIfEmpty(REDIRECT);
    }

    @PostMapping("/update")
    public Mono<String> updateEmp(EmpVo emp) {
        return service.updateEmployee(emp.getId(), emp).thenReturn(REDIRECT);
    }

    @GetMapping("/delete/{id}")
    public Mono<String> deleteEmp(@PathVariable Long id) {
        return service.deleteEmployee(id).thenReturn(REDIRECT);
    }
}

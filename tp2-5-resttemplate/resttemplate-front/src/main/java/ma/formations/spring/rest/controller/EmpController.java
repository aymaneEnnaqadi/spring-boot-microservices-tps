package ma.formations.spring.rest.controller;

import ma.formations.spring.rest.domaine.EmpVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * MVC controller of the front-end: it has NO database.
 * Every action calls the back-end's REST API through RestTemplate, then shows a JSP.
 */
@Controller
public class EmpController {

    private final RestTemplate restTemplate;

    @Value("${server.rest.url}")
    private String url; // http://localhost:9090/rest/emp

    public EmpController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Headers sent with every call: "I send JSON and I want JSON back"
    private HttpHeaders jsonHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    @RequestMapping("/")
    public String showWelcomeFile(Model m) {
        return "index";
    }

    @RequestMapping("/empform")
    public String showform(Model m) {
        m.addAttribute("empVo", new EmpVo());
        return "empform";
    }

    // CREATE: form -> POST http://localhost:9090/rest/emp
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(@ModelAttribute("empVo") EmpVo emp) {
        HttpEntity<EmpVo> entity = new HttpEntity<>(emp, jsonHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
        System.out.println("Response Status Code: " + response.getStatusCode());
        return "redirect:/viewemp"; // will redirect to viewemp request mapping
    }

    // READ ALL: GET http://localhost:9090/rest/emp -> JSON array -> EmpVo[]
    @RequestMapping("/viewemp")
    public String viewemp(Model m) {
        HttpEntity<Void> entity = new HttpEntity<>(jsonHeaders());
        ResponseEntity<EmpVo[]> response = restTemplate.exchange(url, HttpMethod.GET, entity, EmpVo[].class);
        System.out.println("Response Status Code: " + response.getStatusCode());

        EmpVo[] list = response.getBody();
        m.addAttribute("list", list == null ? List.of() : Arrays.asList(list));
        return "viewemp";
    }

    // READ ONE: GET http://localhost:9090/rest/emp/id/{id} -> fills the edit form
    @RequestMapping(value = "/editemp/{id}")
    public String edit(@PathVariable Long id, Model m) {
        HttpEntity<Void> entity = new HttpEntity<>(jsonHeaders());
        ResponseEntity<EmpVo> response = restTemplate.exchange(url + "/id/" + id, HttpMethod.GET, entity, EmpVo.class);
        System.out.println("Response Status Code: " + response.getStatusCode());

        m.addAttribute("empVo", response.getBody());
        return "empeditform";
    }

    // UPDATE: PUT http://localhost:9090/rest/emp/{id}
    // (the PDF re-used POST here; PUT is the HTTP verb for "update", and the back-end has it)
    @RequestMapping(value = "/editsave", method = RequestMethod.POST)
    public String editsave(@ModelAttribute("empVo") EmpVo emp) {
        HttpEntity<EmpVo> entity = new HttpEntity<>(emp, jsonHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url + "/" + emp.getId(), HttpMethod.PUT, entity, String.class);
        System.out.println("Response Status Code: " + response.getStatusCode());
        return "redirect:/viewemp";
    }

    // DELETE: DELETE http://localhost:9090/rest/emp/{id}
    @RequestMapping(value = "/deleteemp/{id}", method = RequestMethod.GET)
    public String delete(@PathVariable Long id) {
        HttpEntity<Void> entity = new HttpEntity<>(jsonHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url + "/" + id, HttpMethod.DELETE, entity, String.class);
        System.out.println("Response Status Code: " + response.getStatusCode());
        return "redirect:/viewemp";
    }
}

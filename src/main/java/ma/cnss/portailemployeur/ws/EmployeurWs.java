package ma.cnss.portailemployeur.ws;

import ma.cnss.portailemployeur.entity.Employeur;
import ma.cnss.portailemployeur.service.EmployeurService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employeurs")
@CrossOrigin("*")
public class EmployeurWs {

    private final EmployeurService service;

    public EmployeurWs(EmployeurService service) {
        this.service = service;
    }

    @PostMapping
    public int save(@RequestBody Employeur employeur) {
        return service.save(employeur);
    }

    @PutMapping
    public int update(@RequestBody Employeur employeur) {
        return service.update(employeur);
    }

    @DeleteMapping("/code/{code}")
    public int deleteByCode(@PathVariable String code) {
        return service.deleteByCode(code);
    }

    @GetMapping("/code/{code}")
    public Employeur findByCode(@PathVariable String code) {
        return service.findByCode(code);
    }

    @GetMapping
    public List<Employeur> findAll() {
        return service.findAll();
    }
}
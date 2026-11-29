package com.example.portailcnss.webservice;

import com.example.portailcnss.entity.DeclarationCotisation;
import com.example.portailcnss.service.DeclarationCotisationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/declarations")
public class DeclarationCotisationWebService {

    private final DeclarationCotisationService service;

    public DeclarationCotisationWebService(DeclarationCotisationService service) {
        this.service = service;
    }

    @GetMapping
    public List<DeclarationCotisation> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public DeclarationCotisation findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public DeclarationCotisation save(@RequestBody DeclarationCotisation declaration) {
        return service.save(declaration);
    }

    @PutMapping("/{id}")
    public DeclarationCotisation update(@PathVariable Long id,
                                        @RequestBody DeclarationCotisation declaration) {
        declaration.setId(id);
        return service.save(declaration);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}

package br.edu.unisal.cadastrospring.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.edu.unisal.cadastrospring.domain.Carro;
import br.edu.unisal.cadastrospring.repos.CarroRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/carros")
public class CarroController {

    private final CarroRepository repo;

    public CarroController(CarroRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Carro> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Carro listarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Carro não encontrado"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carro salvar(@Valid @RequestBody Carro carro) {
        carro.setId(null);
        return repo.save(carro);
    }

    @PutMapping("/{id}")
    public Carro editar(@PathVariable Long id,
            @Valid @RequestBody Carro carro) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Carro não encontrado");
        }
        carro.setId(id);
        return repo.save(carro);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Carro não encontrado");
        }
        repo.deleteById(id);
    }
}

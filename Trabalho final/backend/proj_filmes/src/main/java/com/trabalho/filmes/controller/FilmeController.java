
package com.trabalho.filmes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.trabalho.filmes.model.Filme;
import com.trabalho.filmes.repository.FilmeRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeRepository repository;

    @GetMapping("/all")
    public List<Filme> getAll() {
        return repository.findAll();
    }

    @PostMapping("/add")
    public Filme add(@RequestBody Filme filme) {
        return repository.save(filme);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestBody Filme filme) {
        return repository.findById(id).map(f -> {
            f.setTitulo(filme.getTitulo());
            f.setDiretor(filme.getDiretor());
            f.setAnoLancamento(filme.getAnoLancamento());
            f.setGenero(filme.getGenero());
            f.setClassificacao(filme.getClassificacao());
            f.setDuracao(filme.getDuracao());
            repository.save(f);
            return "Filme atualizado com sucesso!";
        }).orElse("Filme não encontrado!");
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return repository.findById(id).map(f -> {
            repository.delete(f);
            return "Filme deletado com sucesso!";
        }).orElse("Filme não encontrado!");
    }
}

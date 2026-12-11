package br.edu.ifpi.projeto.controller;

import br.edu.ifpi.projeto.model.Livro;
import br.edu.ifpi.projeto.service.LivroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    // RF01 — POST /livros
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livro cadastrar(@RequestBody Livro livro) {
        return service.cadastrar(livro);
    }

    // RF02 — GET /livros
    @GetMapping
    public List<Livro> listar() {
        return service.listar();
    }

    // RF03 — GET /livros/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable("id") Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // RF04 — PUT /livros/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable("id") Long id, @RequestBody Livro livro) {
        return service.atualizar(id, livro)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // RF05 — DELETE /livros/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable("id") Long id) {
        if (service.excluir(id)) {
            return ResponseEntity.noContent().build();   // 204
        }
        return ResponseEntity.notFound().build();        // 404
    }

    // RF06 — GET /livros/busca?titulo=...
    @GetMapping("/busca")
    public List<Livro> buscarPorTitulo(@RequestParam("titulo") String titulo) {
        return service.buscarPorTitulo(titulo);
    }

    // RF06 — GET /livros/genero/{genero}
    @GetMapping("/genero/{genero}")
    public List<Livro> filtrarPorGenero(@PathVariable("genero") String genero) {
        return service.filtrarPorGenero(genero);
    }

    // RF06 — GET /livros/disponiveis
    @GetMapping("/disponiveis")
    public List<Livro> listarDisponiveis() {
        return service.listarDisponiveis();
    }
}

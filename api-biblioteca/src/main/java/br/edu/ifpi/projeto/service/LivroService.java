package br.edu.ifpi.projeto.service;

import br.edu.ifpi.projeto.model.Livro;
import br.edu.ifpi.projeto.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    // RF01 — Cadastrar
    public Livro cadastrar(Livro livro) {
        livro.setId(null);
        return repository.save(livro);
    }

    // RF02 — Listar
    public List<Livro> listar() {
        return repository.findAll();
    }

    // RF03 — Consultar por ID
    public Optional<Livro> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // RF04 — Atualizar (busca o registro, altera os atributos e salva, preservando o ID)
    public Optional<Livro> atualizar(Long id, Livro dados) {
        return repository.findById(id).map(livro -> {
            livro.setTitulo(dados.getTitulo());
            livro.setAutor(dados.getAutor());
            livro.setGenero(dados.getGenero());
            livro.setAnoPublicacao(dados.getAnoPublicacao());
            livro.setDisponivel(dados.getDisponivel());
            return repository.save(livro);
        });
    }

    // RF05 — Excluir (verifica a existência antes de remover)
    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    // RF06 — Busca por título, filtro por gênero e livros disponíveis
    public List<Livro> buscarPorTitulo(String titulo) {
        return repository.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Livro> filtrarPorGenero(String genero) {
        return repository.findByGeneroIgnoreCase(genero);
    }

    public List<Livro> listarDisponiveis() {
        return repository.findByDisponivelTrue();
    }
}

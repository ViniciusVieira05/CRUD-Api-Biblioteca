package br.edu.ifpi.projeto.repository;

import br.edu.ifpi.projeto.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    // RF06 — métodos de consulta derivados do nome (Spring Data JPA)
    List<Livro> findByTituloContainingIgnoreCase(String titulo);

    List<Livro> findByGeneroIgnoreCase(String genero);

    List<Livro> findByDisponivelTrue();
}

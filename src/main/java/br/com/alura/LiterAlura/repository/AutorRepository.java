package br.com.alura.LiterAlura.repository;


import br.com.alura.LiterAlura.model.Autor;
import org.springframework.data.jpa.repository.*;

import java.util.*;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optional<Autor> findByNomeIgnoreCase(String nome);

    @Query("""
            SELECT DISTINCT a FROM Autor a
            LEFT JOIN FETCH a.livros
            WHERE :ano BETWEEN a.anoNascimento AND a.anoFalecimento
            """)
    List<Autor> autoresVivosNoAno(Integer ano);

    @Query("""
            SELECT a FROM Autor a
            LEFT JOIN FETCH a.livros
            """)
    List<Autor> buscarAutoresComLivros();
}
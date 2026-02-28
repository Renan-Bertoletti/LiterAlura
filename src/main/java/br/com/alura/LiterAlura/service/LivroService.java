package br.com.alura.LiterAlura.service;


import br.com.alura.LiterAlura.dto.*;
import br.com.alura.LiterAlura.model.*;
import br.com.alura.LiterAlura.repository.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final GutendexService gutendexService;

    public LivroService(LivroRepository livroRepository,
                        AutorRepository autorRepository,
                        GutendexService gutendexService) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.gutendexService = gutendexService;
    }

    public void buscarESalvarLivro(String titulo) {

        if (livroRepository.findByTituloIgnoreCase(titulo).isPresent()) {
            System.out.println("Livro já cadastrado.");
            return;
        }

        DadosLivro dados = gutendexService.buscarLivro(titulo);

        if (dados == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        DadosAutor dadosAutor = dados.authors().get(0);

        Autor autor = autorRepository.findByNomeIgnoreCase(dadosAutor.name())
                .orElseGet(() -> {
                    Autor novo = new Autor();
                    novo.setNome(dadosAutor.name());
                    novo.setAnoNascimento(dadosAutor.birth_year());
                    novo.setAnoFalecimento(dadosAutor.death_year());
                    return autorRepository.save(novo);
                });

        Livro livro = new Livro();
        livro.setTitulo(dados.title());
        livro.setIdioma(dados.languages().get(0).toUpperCase());
        livro.setDownloads(dados.download_count());
        livro.setAutor(autor);

        livroRepository.save(livro);

        exibirLivro(livro);
    }

    public void exibirLivro(Livro livro) {
        System.out.println("""
                ----- LIVRO -----
                Título: %s
                Autor: %s
                Idioma: %s
                Número de downloads: %d
                -------------------
                """.formatted(
                livro.getTitulo(),
                livro.getAutor().getNome(),
                livro.getIdioma(),
                livro.getDownloads()
        ));
    }

    public void exibirAutor(Autor autor) {

        String livros = autor.getLivros()
                .stream()
                .map(Livro::getTitulo)
                .reduce((l1, l2) -> l1 + ", " + l2)
                .orElse("Nenhum livro cadastrado");

        System.out.println("""
                ----- AUTOR -----
                Autor: %s
                Ano de nascimento: %s
                Ano de falecimento: %s
                Livros: [%s]
                -------------------
                """.formatted(
                autor.getNome(),
                autor.getAnoNascimento() != null ? autor.getAnoNascimento() : "Desconhecido",
                autor.getAnoFalecimento() != null ? autor.getAnoFalecimento() : "Vivo",
                livros
        ));
    }
}
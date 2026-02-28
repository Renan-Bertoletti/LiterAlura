package br.com.alura.LiterAlura.principal;

import br.com.alura.LiterAlura.repository.*;
import br.com.alura.LiterAlura.service.LivroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class Principal implements CommandLineRunner {

    private final LivroService livroService;
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public Principal(LivroService livroService,
                     LivroRepository livroRepository,
                     AutorRepository autorRepository) {
        this.livroService = livroService;
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {

            System.out.println("""
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores
                    4 - Listar autores em determinado ano
                    5 - Listar livros por idioma
                    0 - Sair
                    """);

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.println("Digite o título:");
                    livroService.buscarESalvarLivro(sc.nextLine());
                }
                case 2 -> {
                    var livros = livroRepository.findAll();

                    if (livros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado.");
                    } else {
                        livros.forEach(livroService::exibirLivro);
                    }
                }
                case 3 -> {
                    var autores = autorRepository.buscarAutoresComLivros();

                    if (autores.isEmpty()) {
                        System.out.println("Nenhum autor cadastrado.");
                    } else {
                        autores.forEach(livroService::exibirAutor);
                    }
                }
                case 4 -> {
                    System.out.println("Digite o ano:");
                    int ano = sc.nextInt();

                    var autores = autorRepository.autoresVivosNoAno(ano);

                    if (autores.isEmpty()) {
                        System.out.println("Nenhum autor encontrado nesse ano.");
                    } else {
                        autores.forEach(livroService::exibirAutor);
                    }
                }
                case 5 -> {
                    System.out.println("Idioma (PT, EN, FR, ES):");
                    String idioma = sc.nextLine().toUpperCase();

                    var livros = livroRepository.findByIdiomaIgnoreCase(idioma);

                    if (livros.isEmpty()) {
                        System.out.println("Não existem livros nesse idioma no banco da dados.");
                    } else {
                        livros.forEach(livroService::exibirLivro);
                    }
                }
            }
        }
    }
}
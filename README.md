LiterAlura - Catálogo de Livros
Projeto desenvolvido em Java com Spring Boot que consome a API pública da Gutendex e persiste dados em um banco PostgreSQL.

Objetivo do Projeto:
  Consumir uma API REST externa
  Persistir dados em banco relacional (PostgreSQL)
  Trabalhar com Spring Data JPA
  Aplicar relacionamento entre entidades
  Desenvolver um menu interativo via terminal
  Praticar boas práticas de organização em camadas

O sistema possui 5 opções no terminal:

1 - Buscar livro pelo título
  Consulta diretamente a API Gutendex
  Salva o livro no banco de dados
  Evita duplicidade
  Exibe o livro formatado

2 - Listar livros registrados
  Lista todos os livros salvos no banco
  Exibição formatada

3️ - Listar autores
  Lista todos os autores cadastrados
  Mostra:
    Nome
    Ano de nascimento
    Ano de falecimento
    Livros associados

4️ - Listar autores em determinado ano
  Retorna autores vivos em um ano específico
  Utiliza consulta personalizada com JOIN FETCH

5️ - Listar livros por idioma
  Busca livros por:
    PT (Português)
    EN (Inglês)
    FR (Francês)
    ES (Espanhol)

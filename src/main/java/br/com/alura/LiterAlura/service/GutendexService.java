package br.com.alura.LiterAlura.service;

import br.com.alura.LiterAlura.dto.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Service
public class GutendexService {

    private final String URL_BASE = "https://gutendex.com/books/?search=";

    public DadosLivro buscarLivro(String titulo) {
        try {

            String url = UriComponentsBuilder
                    .fromUri(URI.create("https://gutendex.com/books/"))
                    .queryParam("search", titulo)
                    .build()
                    .toUriString();

            RestTemplate restTemplate = new RestTemplate();
            String json = restTemplate.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();
            DadosResposta resposta = mapper.readValue(json, DadosResposta.class);

            if (resposta.results() == null || resposta.results().isEmpty()) {
                return null;
            }

            return resposta.results()
                    .stream()
                    .filter(l -> l.title() != null &&
                            l.title().equalsIgnoreCase(titulo))
                    .findFirst()
                    .orElse(null);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
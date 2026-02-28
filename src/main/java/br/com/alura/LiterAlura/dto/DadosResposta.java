package br.com.alura.LiterAlura.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosResposta(List<DadosLivro> results) {
}
package br.com.ted.ies.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * O que o front envia no cadastro (POST) e na edição (PUT) da IES.
 * Mesmos campos e mensagens do TED 1.
 */
public record IesRequest(
        @NotBlank(message = "Informe a sigla")
        String sigla,
        @NotBlank(message = "Informe o nome")
        String nome,
        @NotBlank(message = "Informe o e-mail")
        @Email(message = "E-mail inválido")
        String email,
        @NotBlank(message = "Informe o telefone")
        String telefone,
        @NotBlank(message = "Informe o reitor")
        String reitor,
        List<@Valid ProReitoriaDto> proReitorias) {
}

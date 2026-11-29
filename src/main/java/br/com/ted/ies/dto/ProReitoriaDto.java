package br.com.ted.ies.dto;

import br.com.ted.ies.model.ProReitoria;
import jakarta.validation.constraints.NotBlank;

/** Pró-reitoria dentro do JSON da IES (entrada e saída). */
public record ProReitoriaDto(
        Long id,
        @NotBlank(message = "Informe o nome da pró-reitoria")
        String nome,
        @NotBlank(message = "Informe o pró-reitor")
        String titular,
        String nomeacao) {

    public static ProReitoriaDto de(ProReitoria p) {
        return new ProReitoriaDto(p.getId(), p.getNome(), p.getTitular(), p.getNomeacao());
    }
}

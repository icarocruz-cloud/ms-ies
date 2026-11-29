package br.com.ted.ies.dto;

import br.com.ted.ies.model.Ies;
import br.com.ted.ies.model.Status;

import java.time.LocalDateTime;
import java.util.List;

/** O que a API devolve sobre uma IES (mesmo formato que o front do TED 1 usa). */
public record IesResponse(
        Long id,
        String sigla,
        String nome,
        String email,
        String telefone,
        String reitor,
        List<ProReitoriaDto> proReitorias,
        LocalDateTime dataCadastro,
        Status status) {

    public static IesResponse de(Ies ies) {
        return new IesResponse(ies.getId(), ies.getSigla(), ies.getNome(), ies.getEmail(),
                ies.getTelefone(), ies.getReitor(),
                ies.getProReitorias().stream().map(ProReitoriaDto::de).toList(),
                ies.getDataCadastro(), ies.getStatus());
    }
}

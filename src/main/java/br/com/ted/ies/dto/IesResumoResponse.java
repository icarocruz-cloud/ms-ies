package br.com.ted.ies.dto;

import br.com.ted.ies.model.Ies;
import br.com.ted.ies.model.Status;

/**
 * Resposta do endpoint interno GET /interno/ies/{id}.
 * Só o que a Gateway precisa para validar um centro acadêmico (a IES existe? está ativa?).
 */
public record IesResumoResponse(Long id, String sigla, String nome, Status status) {

    public static IesResumoResponse de(Ies ies) {
        return new IesResumoResponse(ies.getId(), ies.getSigla(), ies.getNome(), ies.getStatus());
    }
}

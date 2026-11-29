package br.com.ted.ies.controller;

import br.com.ted.ies.dto.IesResumoResponse;
import br.com.ted.ies.service.IesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints chamados só pela API Gateway (orquestrador), nunca pelo front.
 * Ficam fora de /api/ para a Gateway não expor essas rotas ao público.
 */
@RestController
@RequestMapping("/interno/ies")
@RequiredArgsConstructor
public class IesInternoController {

    private final IesService service;

    /** A Gateway usa para validar a IES de um centro acadêmico (existe? está ativa?). */
    @GetMapping("/{id}")
    public IesResumoResponse buscar(@PathVariable Long id) {
        return service.buscarResumo(id);
    }
}

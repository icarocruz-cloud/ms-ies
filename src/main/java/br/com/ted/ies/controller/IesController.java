package br.com.ted.ies.controller;

import br.com.ted.ies.dto.IesRequest;
import br.com.ted.ies.dto.IesResponse;
import br.com.ted.ies.model.Status;
import br.com.ted.ies.service.IesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints da IES usados pelo front (mesmas URLs do TED 1).
 * A Gateway só deixa chegar aqui quem tem o perfil ADMINISTRADOR.
 */
@RestController
@RequestMapping("/api/admin/ies")
@RequiredArgsConstructor
public class IesController {

    private final IesService service;

    @GetMapping
    public List<IesResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public IesResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public IesResponse salvar(@Valid @RequestBody IesRequest dados) {
        return service.salvar(dados);
    }

    @PutMapping("/{id}")
    public IesResponse atualizar(@PathVariable Long id, @Valid @RequestBody IesRequest dados) {
        return service.atualizar(id, dados);
    }

    @PatchMapping("/{id}/inativar")
    public IesResponse inativar(@PathVariable Long id) {
        return service.alterarStatus(id, Status.INATIVO);
    }

    @PatchMapping("/{id}/reativar")
    public IesResponse reativar(@PathVariable Long id) {
        return service.alterarStatus(id, Status.ATIVO);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}

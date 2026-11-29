package br.com.ted.ies.service;

import br.com.ted.ies.dto.IesRequest;
import br.com.ted.ies.dto.IesResponse;
import br.com.ted.ies.dto.IesResumoResponse;
import br.com.ted.ies.dto.ProReitoriaDto;
import br.com.ted.ies.exception.NaoEncontradoException;
import br.com.ted.ies.model.Ies;
import br.com.ted.ies.model.ProReitoria;
import br.com.ted.ies.model.Status;
import br.com.ted.ies.repository.IesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Regras da IES (vieram do IesService do TED 1).
 *
 * Mudanças em relação ao TED 1:
 * - A auditoria saiu daqui: quem grava o log agora é a API Gateway.
 * - "A IES possui centros acadêmicos e não pode ser excluída" saiu daqui: os centros
 *   são do ms-centro-academico, então quem checa é a Gateway (orquestrador) antes do DELETE.
 */
@Service
@RequiredArgsConstructor
public class IesService {

    private final IesRepository repository;

    public List<IesResponse> listar() {
        return repository.findAll().stream().map(IesResponse::de).toList();
    }

    public IesResponse buscar(Long id) {
        return IesResponse.de(buscarEntidade(id));
    }

    public IesResumoResponse buscarResumo(Long id) {
        return IesResumoResponse.de(buscarEntidade(id));
    }

    /** Cadastro: nasce ATIVA e com a data de agora (igual ao TED 1). */
    @Transactional
    public IesResponse salvar(IesRequest dados) {
        Ies ies = new Ies();
        copiar(dados, ies);
        ies.setDataCadastro(LocalDateTime.now());
        ies.setStatus(Status.ATIVO);
        return IesResponse.de(repository.saveAndFlush(ies));
    }

    /** Edição: mantém a data de cadastro e o status (igual ao TED 1). */
    @Transactional
    public IesResponse atualizar(Long id, IesRequest dados) {
        Ies ies = buscarEntidade(id);
        copiar(dados, ies);
        return IesResponse.de(repository.saveAndFlush(ies));
    }

    @Transactional
    public IesResponse alterarStatus(Long id, Status status) {
        Ies ies = buscarEntidade(id);
        ies.setStatus(status);
        return IesResponse.de(repository.save(ies));
    }

    /** Só exclui. A checagem de centros vinculados é feita pela Gateway antes de chamar aqui. */
    @Transactional
    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private Ies buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new NaoEncontradoException("IES não encontrada"));
    }

    /** Copia os campos do JSON para a entidade e refaz a lista de pró-reitorias. */
    private void copiar(IesRequest dados, Ies ies) {
        ies.setSigla(dados.sigla());
        ies.setNome(dados.nome());
        ies.setEmail(dados.email());
        ies.setTelefone(dados.telefone());
        ies.setReitor(dados.reitor());
        // orphanRemoval: as pró-reitorias que saíram da lista são apagadas do banco.
        ies.getProReitorias().clear();
        if (dados.proReitorias() != null) {
            for (ProReitoriaDto p : dados.proReitorias()) {
                ProReitoria pro = new ProReitoria();
                pro.setNome(p.nome());
                pro.setTitular(p.titular());
                pro.setNomeacao(p.nomeacao());
                ies.getProReitorias().add(pro);
            }
        }
    }
}

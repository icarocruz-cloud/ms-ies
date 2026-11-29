package br.com.ted.ies.config;

import br.com.ted.ies.model.Ies;
import br.com.ted.ies.model.Status;
import br.com.ted.ies.repository.IesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Carga inicial igual ao DataLoader do TED 1: IES id 1 = UCSAL.
 * O centro CCET (ms-centro-academico) aponta para iesId 1.
 */
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final IesRepository repository;

    @Override
    public void run(String... args) {
        if (repository.existsBySigla("UCSAL")) {
            return;
        }
        Ies ucsal = new Ies();
        ucsal.setSigla("UCSAL");
        ucsal.setNome("Universidade Católica do Salvador");
        ucsal.setEmail("contato@ucsal.br");
        ucsal.setTelefone("(71) 3203-8800");
        ucsal.setReitor("Reitor da UCSAL");
        ucsal.setDataCadastro(LocalDateTime.now());
        ucsal.setStatus(Status.ATIVO);
        repository.save(ucsal);
    }
}

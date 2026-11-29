package br.com.ted.ies.repository;

import br.com.ted.ies.model.Ies;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IesRepository extends JpaRepository<Ies, Long> {

    /** Usado pela carga inicial para não duplicar a UCSAL. */
    boolean existsBySigla(String sigla);
}

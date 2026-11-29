package br.com.ted.ies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Pró-reitoria de uma IES. Igual ao TED 1: não tem URL própria,
 * é criada, editada e removida dentro do JSON da IES.
 */
@Entity
@Getter
@Setter
public class ProReitoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    /** Nome do pró-reitor. */
    private String titular;

    private String nomeacao;
}

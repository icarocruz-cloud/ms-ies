package br.com.ted.ies.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Instituição de Ensino Superior (igual ao TED 1).
 * As pró-reitorias ficam DENTRO da IES (mesmo microserviço), por isso
 * aqui o relacionamento JPA continua existindo.
 */
@Entity
@Getter
@Setter
public class Ies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String sigla;

    private String nome;
    private String email;
    private String telefone;
    private String reitor;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "ies_id")
    private List<ProReitoria> proReitorias = new ArrayList<>();

    private LocalDateTime dataCadastro;

    @Enumerated(EnumType.STRING)
    private Status status;
}

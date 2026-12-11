package com.abicap.ponteescola_api.domain.turma.professores_turmas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class ProfessoresTurmaId implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "administrador_id", nullable = false)
    private Long administradorId;

    @Column(name = "turma_id", nullable = false)
    private Long turmaId;
}

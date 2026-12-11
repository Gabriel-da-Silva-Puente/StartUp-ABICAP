package com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos;

import com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos.model.Avisos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AvisosRepository extends JpaRepository<Avisos,  Long> {

    Optional<Avisos> findByTitulo(String titulo);


}

package com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos;

import com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos.dto.DTOAvisosForm;
import com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos.model.Avisos;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("avisos")
@RequiredArgsConstructor
public class AvisosCotroller {

    private final AvisosService avisosService;

    @PostMapping
    public ResponseEntity<?> criarAviso(@Valid @RequestBody DTOAvisosForm dados) {

        avisosService.criarAviso(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body(dados);
    }
}

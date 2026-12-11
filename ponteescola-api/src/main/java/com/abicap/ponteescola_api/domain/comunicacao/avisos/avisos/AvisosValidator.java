package com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos;

import com.abicap.ponteescola_api.common.validation.CampoInvalido;
import com.abicap.ponteescola_api.common.validation.ValidationResult;
import com.abicap.ponteescola_api.domain.comunicacao.avisos.avisos.dto.DTOAvisosForm;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AvisosValidator {

    private final AvisosRepository avisosRepository;

    public ValidationResult validar(DTOAvisosForm avisosForm) {
        var result = ValidationResult.novo();

        if(avisosRepository.findByTitulo(avisosForm.titulo()).isPresent()) {
            result.add(new CampoInvalido("Titulo", "Titulo ja cadastrado"));
        }

        return result;
    }
}

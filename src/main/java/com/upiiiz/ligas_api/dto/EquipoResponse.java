package com.upiiiz.ligas_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EquipoResponse {
    private Long id;
    private String nombre;
    private Long ligaId;
    private String ligaNombre;
}


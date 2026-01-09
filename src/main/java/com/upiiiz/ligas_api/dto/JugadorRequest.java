package com.upiiiz.ligas_api.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class JugadorRequest {

    private String nombre;
    private String posicion;
    private Integer edad;
    private Long equipoId;

}


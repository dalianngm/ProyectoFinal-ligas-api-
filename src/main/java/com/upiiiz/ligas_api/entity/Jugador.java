package com.upiiiz.ligas_api.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int edad;
    private String posicion;

    @ManyToOne
    @JoinColumn(name = "equipo_id", nullable = false)
    @JsonManagedReference
    private Equipo equipo;
}

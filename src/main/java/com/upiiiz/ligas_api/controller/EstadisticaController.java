package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.entity.Equipo;
import com.upiiiz.ligas_api.repository.EquipoRepository;
import com.upiiiz.ligas_api.service.EstadisticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
@RequiredArgsConstructor
public class EstadisticaController {

    private final EquipoRepository equipoRepository;
    private final EstadisticaService estadisticaService;

    @GetMapping("/ganadores")
    public List<Equipo> equiposConMasPartidosGanados() {
        return estadisticaService.equiposConMasPartidosGanados();
    }


    @GetMapping("/equipos-por-liga")
    public List<Object[]> equiposPorLiga() {
        return equipoRepository.equiposPorLiga();
    }

    @GetMapping("/promedio-jugadores")
    public Double promedioJugadores() {
        return equipoRepository.promedioJugadoresPorEquipo();
    }

}




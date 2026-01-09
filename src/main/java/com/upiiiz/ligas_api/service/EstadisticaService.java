package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.entity.Equipo;
import com.upiiiz.ligas_api.repository.EquipoRepository;
import com.upiiiz.ligas_api.repository.EstadisticasRepository;
import com.upiiiz.ligas_api.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EstadisticaService {

    private final EquipoRepository equipoRepository;

    // ✅ Equipos con más victorias
    private final EstadisticasRepository estadisticasRepository;

    public List<Equipo> equiposConMasPartidosGanados() {
        return equipoRepository.findEquiposConMasVictorias();
    }


    // ✅ Número de equipos por liga
    public Map<String, Integer> equiposPorLiga() {
        Map<String, Integer> resultado = new HashMap<>();
        equipoRepository.findAll().forEach(e -> {
            if (e.getLiga() != null) {
                String liga = e.getLiga().getNombre();
                resultado.put(liga, resultado.getOrDefault(liga, 0) + 1);
            }
        });
        return resultado;
    }

    // ✅ Número de jugadores por equipo
    public Map<String, Integer> jugadoresPorEquipo() {
        Map<String, Integer> resultado = new HashMap<>();
        equipoRepository.findAll().forEach(e ->
                resultado.put(e.getNombre(), e.getJugadores().size())
        );
        return resultado;
    }
}




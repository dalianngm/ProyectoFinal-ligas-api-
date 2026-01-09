package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.entity.Equipo;
import com.upiiiz.ligas_api.entity.Jugador;
import com.upiiiz.ligas_api.repository.EquipoRepository;
import com.upiiiz.ligas_api.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JugadorService {

    private final JugadorRepository jugadorRepository;
    private final EquipoRepository equipoRepository;

    public Jugador create(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    public List<Jugador> getAll() {
        return jugadorRepository.findAll();
    }

    public Jugador getById(Long id) {
        return jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
    }

    public Jugador update(Long id, Jugador jugador) {
        Jugador existente = getById(id);

        existente.setNombre(jugador.getNombre());
        existente.setEdad(jugador.getEdad());
        existente.setPosicion(jugador.getPosicion());

        if (jugador.getEquipo() != null && jugador.getEquipo().getId() != null) {
            Equipo equipo = equipoRepository.findById(jugador.getEquipo().getId())
                    .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));
            existente.setEquipo(equipo);
        }

        return jugadorRepository.save(existente);
    }

    public void delete(Long id) {
        jugadorRepository.deleteById(id);
    }

    public List<Jugador> getByEquipo(Long equipoId) {
        return jugadorRepository.findByEquipoId(equipoId);
    }

}

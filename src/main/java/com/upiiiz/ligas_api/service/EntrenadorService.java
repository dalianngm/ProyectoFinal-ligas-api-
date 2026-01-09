package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.entity.Entrenador;
import com.upiiiz.ligas_api.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public List<Entrenador> getAll() {
        return entrenadorRepository.findAll();
    }

    public Entrenador getById(Long id) {
        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
    }

    public Entrenador create(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    public Entrenador update(Long id, Entrenador datos) {
        Entrenador existente = getById(id);

        existente.setNombre(datos.getNombre());
        existente.setEdad(datos.getEdad());
        existente.setEquipo(datos.getEquipo());

        return entrenadorRepository.save(existente);
    }

    public void delete(Long id) {
        entrenadorRepository.deleteById(id);
    }
}

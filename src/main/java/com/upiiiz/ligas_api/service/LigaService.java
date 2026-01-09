package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.entity.Liga;
import com.upiiiz.ligas_api.repository.LigaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LigaService {

    private final LigaRepository ligaRepository;

    public List<Liga> getAll() {
        return ligaRepository.findAll();
    }

    public Liga getById(Long id) {
        return ligaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Liga no encontrada"));
    }

    public Liga create(Liga liga) {
        return ligaRepository.save(liga);
    }

    public Liga update(Long id, Liga liga) {
        Liga existente = getById(id);
        existente.setNombre(liga.getNombre());
        existente.setPais(liga.getPais());
        return ligaRepository.save(existente);
    }

    public void delete(Long id) {
        ligaRepository.deleteById(id);
    }

    public Map<String, Integer> equiposPorLiga() {

        Map<String, Integer> resultado = new HashMap<>();

        ligaRepository.equiposPorLiga()
                .forEach(r -> resultado.put((String) r[0], ((Long) r[1]).intValue()));

        return resultado;
    }

}


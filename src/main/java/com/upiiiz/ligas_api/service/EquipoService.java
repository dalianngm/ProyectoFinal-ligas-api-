package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.dto.EquipoRequest;
import com.upiiiz.ligas_api.dto.EquipoResponse;
import com.upiiiz.ligas_api.entity.Equipo;
import com.upiiiz.ligas_api.entity.Liga;
import com.upiiiz.ligas_api.repository.EquipoRepository;
import com.upiiiz.ligas_api.repository.LigaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final LigaRepository ligaRepository;

    public EquipoResponse create(EquipoRequest request) {

        Liga liga = ligaRepository.findById(request.getLigaId())
                .orElseThrow(() -> new RuntimeException("Liga no encontrada"));

        Equipo equipo = Equipo.builder()
                .nombre(request.getNombre())
                .liga(liga)
                .build();

        equipo = equipoRepository.save(equipo);

        return mapToResponse(equipo);
    }

    public List<EquipoResponse> findAll() {
        return equipoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public EquipoResponse findById(Long id) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        return mapToResponse(equipo);
    }

    public EquipoResponse update(Long id, EquipoRequest request) {

        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        Liga liga = ligaRepository.findById(request.getLigaId())
                .orElseThrow(() -> new RuntimeException("Liga no encontrada"));

        equipo.setNombre(request.getNombre());
        equipo.setLiga(liga);

        return mapToResponse(equipoRepository.save(equipo));
    }

    public void delete(Long id) {
        equipoRepository.deleteById(id);
    }

    private EquipoResponse mapToResponse(Equipo equipo) {
        return EquipoResponse.builder()
                .id(equipo.getId())
                .nombre(equipo.getNombre())
                .ligaId(equipo.getLiga().getId())
                .ligaNombre(equipo.getLiga().getNombre())
                .build();
    }
}


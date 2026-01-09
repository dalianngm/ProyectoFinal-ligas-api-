package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.entity.Equipo;
import com.upiiiz.ligas_api.entity.Liga;
import com.upiiiz.ligas_api.repository.EquipoRepository;
import com.upiiiz.ligas_api.service.LigaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ligas")
@RequiredArgsConstructor
public class LigaController {

    private final LigaService ligaService;
    private final EquipoRepository equipoRepository;

    @GetMapping
    public List<Liga> getAll() {
        return ligaService.getAll();
    }

    @GetMapping("/{id}")
    public Liga getById(@PathVariable Long id) {
        return ligaService.getById(id);
    }

    @GetMapping("/{id}/equipos")
    public ResponseEntity<List<Equipo>> obtenerEquiposPorLiga(@PathVariable Long id) {
        List<Equipo> equipos = equipoRepository.findByLigaId(id);
        return ResponseEntity.ok(equipos);
    }

    @PostMapping
    public Liga create(@RequestBody Liga liga) {
        return ligaService.create(liga);
    }

    @PutMapping("/{id}")
    public Liga update(@PathVariable Long id, @RequestBody Liga liga) {
        return ligaService.update(id, liga);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ligaService.delete(id);
    }


}

package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.dto.EquipoRequest;
import com.upiiiz.ligas_api.dto.EquipoResponse;
import com.upiiiz.ligas_api.entity.Jugador;
import com.upiiiz.ligas_api.repository.JugadorRepository;
import com.upiiiz.ligas_api.service.EquipoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
@RequiredArgsConstructor
public class EquipoController {

    private final EquipoService equipoService;
    private final JugadorRepository jugadorRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipoResponse create(@RequestBody EquipoRequest request) {
        return equipoService.create(request);
    }

    @GetMapping
    public List<EquipoResponse> findAll() {
        return equipoService.findAll();
    }

    @GetMapping("/{id}/jugadores")
    public ResponseEntity<List<Jugador>> obtenerJugadoresPorEquipo(@PathVariable Long id) {
        List<Jugador> jugadores = jugadorRepository.findByEquipoId(id);
        return ResponseEntity.ok(jugadores);
    }

    @GetMapping("/{id}")
    public EquipoResponse findById(@PathVariable Long id) {
        return equipoService.findById(id);
    }

    @PutMapping("/{id}")
    public EquipoResponse update(
            @PathVariable Long id,
            @RequestBody EquipoRequest request
    ) {
        return equipoService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        equipoService.delete(id);
    }
}


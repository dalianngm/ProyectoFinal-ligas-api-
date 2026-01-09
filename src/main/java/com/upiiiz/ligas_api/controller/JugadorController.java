package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.dto.JugadorRequest;
import com.upiiiz.ligas_api.entity.Jugador;
import com.upiiiz.ligas_api.service.JugadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class JugadorController {

    private final JugadorService jugadorService;

    @GetMapping
    public List<Jugador> getAll() {
        return jugadorService.getAll();
    }

    @GetMapping("/equipo/{equipoId}")
    public List<Jugador> jugadoresPorEquipo(@PathVariable Long equipoId) {
        return jugadorService.getByEquipo(equipoId);
    }

    @GetMapping("/{id}")
    public Jugador getById(@PathVariable Long id) {
        return jugadorService.getById(id);
    }

    @PostMapping
    public Jugador create(@RequestBody Jugador jugador) {
        return jugadorService.create(jugador);
    }

    @PutMapping("/{id}")
    public Jugador update(@PathVariable Long id, @RequestBody Jugador jugador) {
        return jugadorService.update(id, jugador);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        jugadorService.delete(id);
    }
}






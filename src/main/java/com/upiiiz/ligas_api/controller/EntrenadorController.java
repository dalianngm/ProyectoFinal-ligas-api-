package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.entity.Entrenador;
import com.upiiiz.ligas_api.service.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenadores")
@RequiredArgsConstructor
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    @GetMapping
    public List<Entrenador> getAll() {
        return entrenadorService.getAll();
    }

    @GetMapping("/{id}")
    public Entrenador getById(@PathVariable Long id) {
        return entrenadorService.getById(id);
    }

    @PostMapping
    public Entrenador create(@RequestBody Entrenador entrenador) {
        return entrenadorService.create(entrenador);
    }

    @PutMapping("/{id}")
    public Entrenador update(
            @PathVariable Long id,
            @RequestBody Entrenador entrenador
    ) {
        return entrenadorService.update(id, entrenador);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        entrenadorService.delete(id);
    }
}


package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.entity.Competencia;
import com.upiiiz.ligas_api.service.CompetenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competencias")
@RequiredArgsConstructor
public class CompetenciaController {

    private final CompetenciaService competenciaService;

    @GetMapping
    public List<Competencia> getAll() {
        return competenciaService.getAll();
    }

    @GetMapping("/{id}")
    public Competencia getById(@PathVariable Long id) {
        return competenciaService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Competencia> create(@RequestBody Competencia competencia) {
        return ResponseEntity.ok(competenciaService.create(competencia));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Competencia> update(
            @PathVariable Long id,
            @RequestBody Competencia competencia) {

        return ResponseEntity.ok(
                competenciaService.update(id, competencia)
        );
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        competenciaService.delete(id);
    }
}


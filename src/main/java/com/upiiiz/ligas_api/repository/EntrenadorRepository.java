package com.upiiiz.ligas_api.repository;

import com.upiiiz.ligas_api.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
    List<Entrenador> findByEquipoId(Long equipoId);
}


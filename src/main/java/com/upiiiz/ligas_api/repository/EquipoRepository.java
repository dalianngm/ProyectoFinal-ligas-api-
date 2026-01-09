package com.upiiiz.ligas_api.repository;

import com.upiiiz.ligas_api.entity.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByLigaId(Long ligaId);

    @Query("SELECT e FROM Equipo e ORDER BY e.victorias DESC")
    List<Equipo> findEquiposConMasVictorias();

    @Query("SELECT l.nombre, COUNT(e) FROM Liga l JOIN l.equipos e GROUP BY l.nombre")
    List<Object[]> equiposPorLiga();

    @Query("SELECT AVG(SIZE(e.jugadores)) FROM Equipo e")
    Double promedioJugadoresPorEquipo();

}


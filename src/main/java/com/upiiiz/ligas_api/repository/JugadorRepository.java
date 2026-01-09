package com.upiiiz.ligas_api.repository;

import com.upiiiz.ligas_api.entity.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByEquipoId(Long equipoId);

    @Query(
            "SELECT e.nombre, COUNT(j) " +
                    "FROM Jugador j JOIN j.equipo e " +
                    "GROUP BY e.nombre"
    )
    List<Object[]> jugadoresPorEquipo();
}





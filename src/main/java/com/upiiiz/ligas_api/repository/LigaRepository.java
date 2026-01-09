package com.upiiiz.ligas_api.repository;

import com.upiiiz.ligas_api.entity.Liga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LigaRepository extends JpaRepository<Liga, Long> {

    @Query(
            "SELECT l.nombre, COUNT(e) " +
                    "FROM Liga l " +
                    "LEFT JOIN l.equipos e " +
                    "GROUP BY l.nombre"
    )
    List<Object[]> equiposPorLiga();
}



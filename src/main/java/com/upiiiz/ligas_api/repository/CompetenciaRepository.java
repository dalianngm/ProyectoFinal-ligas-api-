package com.upiiiz.ligas_api.repository;

import com.upiiiz.ligas_api.entity.Competencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompetenciaRepository extends JpaRepository<Competencia, Long> {

    @Query(
            "SELECT c.equipoLocal.nombre, COUNT(c) " +
                    "FROM Competencia c " +
                    "WHERE c.golesLocal > c.golesVisitante " +
                    "GROUP BY c.equipoLocal.nombre " +
                    "ORDER BY COUNT(c) DESC"
    )
    List<Object[]> equiposGanadoresLocal();
}



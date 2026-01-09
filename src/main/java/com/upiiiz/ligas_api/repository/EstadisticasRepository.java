package com.upiiiz.ligas_api.repository;

import com.upiiiz.ligas_api.entity.Competencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstadisticasRepository extends JpaRepository<Competencia, Long> {

    @Query("""
        SELECT 
            CASE 
                WHEN c.golesLocal > c.golesVisitante THEN el.nombre
                WHEN c.golesVisitante > c.golesLocal THEN ev.nombre
            END,
            COUNT(c.id)
        FROM Competencia c
        JOIN c.equipoLocal el
        JOIN c.equipoVisitante ev
        WHERE c.golesLocal <> c.golesVisitante
        GROUP BY 
            CASE 
                WHEN c.golesLocal > c.golesVisitante THEN el.nombre
                WHEN c.golesVisitante > c.golesLocal THEN ev.nombre
            END
        ORDER BY COUNT(c.id) DESC
    """)
    List<Object[]> equiposConMasVictorias();
}



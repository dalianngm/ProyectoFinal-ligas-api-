package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.entity.Competencia;
import com.upiiiz.ligas_api.entity.Equipo;
import com.upiiiz.ligas_api.repository.CompetenciaRepository;
import com.upiiiz.ligas_api.repository.EquipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompetenciaService {

    private final CompetenciaRepository competenciaRepository;
    private final EquipoRepository equipoRepository;

    public List<Competencia> getAll() {
        return competenciaRepository.findAll();
    }

    public Competencia getById(Long id) {
        return competenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Competencia no encontrada"));
    }

    public Competencia create(Competencia competencia) {

        // Validación: equipos distintos
        if (competencia.getEquipoLocal().getId()
                .equals(competencia.getEquipoVisitante().getId())) {
            throw new RuntimeException("Los equipos no pueden ser iguales");
        }

        // Guardar competencia
        Competencia guardada = competenciaRepository.save(competencia);

        // Si hay resultado, actualizar victorias
        if (competencia.getGolesLocal() != null && competencia.getGolesVisitante() != null) {

            if (competencia.getGolesLocal() > competencia.getGolesVisitante()) {
                Equipo ganador = equipoRepository.findById(
                        competencia.getEquipoLocal().getId()
                ).orElseThrow();

                Integer victorias = ganador.getVictorias();
                if (victorias == null) {
                    victorias = 0;
                }

                ganador.setVictorias(victorias + 1);
                equipoRepository.save(ganador);
            }

            if (competencia.getGolesVisitante() > competencia.getGolesLocal()) {
                Equipo ganador = equipoRepository.findById(
                        competencia.getEquipoVisitante().getId()
                ).orElseThrow();

                Integer victorias = ganador.getVictorias();
                if (victorias == null) {
                    victorias = 0;
                }

                ganador.setVictorias(victorias + 1);
                equipoRepository.save(ganador);
            }
        }

        return guardada;
    }

    public Competencia update(Long id, Competencia datos) {

        Competencia existente = competenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Competencia no encontrada"));

        existente.setGolesLocal(datos.getGolesLocal());
        existente.setGolesVisitante(datos.getGolesVisitante());
        existente.setFecha(datos.getFecha());

        if (datos.getGolesLocal() != null && datos.getGolesVisitante() != null) {

            if (datos.getGolesLocal() > datos.getGolesVisitante()) {
                Equipo ganador = existente.getEquipoLocal();

                Integer victorias = ganador.getVictorias();
                if (victorias == null) {
                    victorias = 0;
                }

                ganador.setVictorias(victorias + 1);
                equipoRepository.save(ganador);
            }

            if (datos.getGolesVisitante() > datos.getGolesLocal()) {
                Equipo ganador = existente.getEquipoVisitante();

                Integer victorias = ganador.getVictorias();
                if (victorias == null) {
                    victorias = 0;
                }

                ganador.setVictorias(victorias + 1);
                equipoRepository.save(ganador);
            }
        }

        return competenciaRepository.save(existente);
    }

    public void delete(Long id) {
        competenciaRepository.deleteById(id);
    }
}

package com.uts.saberpro.repository;

import com.uts.saberpro.entity.ResultadoSaberPro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ResultadoRepository extends JpaRepository<ResultadoSaberPro, Long> {
    List<ResultadoSaberPro>   findByEstudianteId(Long estudianteId);
    Optional<ResultadoSaberPro> findFirstByEstudianteIdOrderByFechaRegistroDesc(Long estudianteId);
    List<ResultadoSaberPro>   findByEstudianteNumeroDocumento(String numeroDocumento);
    List<ResultadoSaberPro>   findByEstudianteFacultadId(Long facultadId);
}

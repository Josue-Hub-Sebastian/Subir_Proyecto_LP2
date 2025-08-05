package com.cibertec.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cibertec.app.entity.HorarioServicio;
import java.time.LocalDate;
import java.util.List;

public interface HorarioServicioRepository extends JpaRepository<HorarioServicio, Long> {
    List<HorarioServicio> findByServicioIdAndFecha(Long servicioId, LocalDate fecha);
    List<HorarioServicio> findByEstado(String estado);
	
    List<HorarioServicio> findByServicioIdAndEstado(Long servicioId, String string);
}

package com.cibertec.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cibertec.app.entity.Servicio;
import java.util.List;
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    List<Servicio> findByTipoServicioId(Long tipoServicioId);
}

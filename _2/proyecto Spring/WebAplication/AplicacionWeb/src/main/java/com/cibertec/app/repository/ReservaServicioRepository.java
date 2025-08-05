package com.cibertec.app.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cibertec.app.entity.ReservaServicio;
import java.util.List;

public interface ReservaServicioRepository extends JpaRepository<ReservaServicio, Long> {
    List<ReservaServicio> findByReservaId(Long reservaId);
    
    @Query("""
    	    SELECT COUNT(rs) > 0
    	    FROM ReservaServicio rs
    	    WHERE rs.reserva.id = :reservaId
    	    AND rs.horario.id = :horarioId
    	""")
    	boolean yaReservado(@Param("reservaId") Long reservaId, @Param("horarioId") Long horarioId);
}
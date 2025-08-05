package com.cibertec.app.repository;

import com.cibertec.app.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long>{

	@Query("""
		    SELECT COUNT(r) > 0 FROM Reserva r
		    WHERE r.habitacion.id = :habitacionId
		    AND r.fechaEntrada < :salida AND r.fechaSalida > :entrada
		""")
		boolean existeReservaEnRango(
		    @Param("habitacionId") Long habitacionId,
		    @Param("entrada") LocalDate entrada,
		    @Param("salida") LocalDate salida
		);

    
	
    //lista reserva por usuario
    List<Reserva> findByUsuarioId(Long usuarioId);
    
    
    @Query("""
    	    SELECT r FROM Reserva r
    	    JOIN FETCH r.usuario
    	    JOIN FETCH r.habitacion
    	    LEFT JOIN FETCH r.listaReservaServicios rs
    	    LEFT JOIN FETCH rs.horario h
    	    LEFT JOIN FETCH h.servicio
    	    WHERE r.id = :id
    	    """)
    	Reserva obtenerReservaConTodoPorId(@Param("id") Long id);

    //probando si funciona pintarlo de color las fechas uwu
    // List<Reserva> findByHabitacionId(Long habitacionId);
    // no funciono xd
    
   //restriccion para que no se pueda reservar servicios si el cliente no ha reservado primero una habitacion
    @Query("""
    	       SELECT CASE WHEN COUNT(r)>0 THEN TRUE ELSE FALSE END
    	       FROM   Reserva r
    	       WHERE  r.usuario.id = :usuarioId
    	         AND  :fecha BETWEEN r.fechaEntrada AND r.fechaSalida
    	       """)
    	boolean existeReservaParaFecha(Long usuarioId, LocalDate fecha);
}

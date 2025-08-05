package com.cibertec.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.app.entity.ReservaServicio;

@Repository
public interface ReporteRepository extends JpaRepository<ReservaServicio, Long> {

  //REPORTES
    
    @Query("""
    	    SELECT r.fechaEntrada, COUNT(r.id), SUM(r.total)
    	    FROM Reserva r
    	    GROUP BY r.fechaEntrada
    	    ORDER BY r.fechaEntrada
    	""")
    List<Object[]> obtenerResumenPorFecha();
    //Fecha
    //# de reservas por fecha
    //Dinero total de reservas

    	@Query(value = "SELECT h.nombre, COUNT(r.id), SUM(r.total) " +
                "FROM reserva r " +
                "JOIN habitacion h ON r.habitacion_id = h.id_hab " +
                "GROUP BY h.nombre " +
                "ORDER BY h.nombre", nativeQuery = true)
    	
    List<Object[]> reporteReservasPorHabitacion();
    //Nombre jabitacion
    // # de veces reservadas
    // Dinero generado
 
 //REPORTES
 
 @Query("SELECT r.fechaEntrada, COUNT(r.id) FROM Reserva r GROUP BY r.fechaEntrada ORDER BY r.fechaEntrada")
 List<Object[]> obtenerReporteReservasPorFecha();


	
    @Query(value = """
        SELECT s.nombre, COUNT(rs.id) AS veces_reservado, SUM(s.precio) AS total_ingresos
        FROM reserva_servicio rs
        JOIN horario_servicio hs ON rs.horario_id = hs.id
        JOIN servicio s ON hs.servicio_id = s.id
        GROUP BY s.nombre
        ORDER BY veces_reservado DESC
        """, nativeQuery = true)
    List<Object[]> reporteServiciosMasSolicitados();
    
    @Query(value = """
    		SELECT
    			(SELECT COUNT(*) FROM reserva) AS total_reservas,
    			(SELECT COUNT(*) FROM reserva_servicio) AS total_servicios_reservados,
    			(SELECT COUNT(*) FROM habitacion) AS total_habitaciones,
    			(SELECT COUNT(*) FROM servicio) AS total_servicios,
    			(SELECT SUM(total) FROM reserva) AS total_ingresos_reservas,
    			(SELECT SUM(s.precio) FROM reserva_servicio rs
    			 JOIN horario_servicio hs ON rs.horario_id = hs.id
    			 JOIN servicio s ON hs.servicio_id = s.id) AS total_ingresos_servicios,
    			(SELECT COUNT(*) FROM usuarios) AS total_usuarios
    	""", nativeQuery = true)
    	List<Object[]> obtenerResumenGeneral();



}

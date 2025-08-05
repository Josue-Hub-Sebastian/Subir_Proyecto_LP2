package com.cibertec.app.repository;


import com.cibertec.app.entity.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitacion, Long>{
	

	@Query("SELECT h FROM Habitacion h WHERE h.tipoHabitacion.id = :tipoId AND h.maxPersonas >= :personas")
	List<Habitacion> buscarHabitaciones(@Param("tipoId") Long tipoId, @Param("personas") Integer personas);
	
	@Query("SELECT h FROM Habitacion h WHERE h.id NOT IN (SELECT r.habitacion.id FROM Reserva r)")
			List<Habitacion> obtenerHabitacionesNoReservadas();
	
	@Query("SELECT h FROM Habitacion h WHERE h.id IN (SELECT r.habitacion.id FROM Reserva r)")
			List<Habitacion> obtenerHabitacionesReservadas();
}

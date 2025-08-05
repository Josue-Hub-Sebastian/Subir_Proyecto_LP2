package com.cibertec.app.service;

import com.cibertec.app.entity.Habitacion;

import java.util.List;

public interface HabitacionService {

	List<Habitacion> buscarHabitaciones(Long tipoId ,Integer personas);
	
	Habitacion buscarporId(Long Id);
	
	List<Habitacion> obtenerHabitacionesNoReservadas();
	List<Habitacion> obtenerHabitacionesReservadas();

	
}

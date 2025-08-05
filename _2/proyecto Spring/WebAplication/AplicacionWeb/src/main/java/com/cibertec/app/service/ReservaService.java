	package com.cibertec.app.service;

import com.cibertec.app.entity.Reserva;

import java.time.LocalDate;
import java.util.List;

public interface ReservaService {
	//metodo
	void guardar(Reserva reserva);
	//en caso a verdadero
	boolean habitacionReservaEnRango(Long habitacionId, LocalDate entrada, LocalDate salida);
	//traer o llamar las reservas
	List<Reserva> obtenerReservasPorUsuario(Long usuarioId);
	
	Reserva obtenerPorId(Long id);
	
	Reserva obtenerReservaConTodoPorId(Long id); //para el psf es lo mismo?si pero ya ni tiempo para pruebas xd

	
	// List<String> obtenerFechasReservadas(Long habitacionId);

	
	//
	List<Reserva> listarTodos();
	
	List<Reserva> listarTodasHabitaciones();
	
	//restriccion para que no se pueda reservar servicios si el cliente no ha reservado primero una habitacion
	boolean usuarioTieneReservaElDia(Long usuarioId, LocalDate fecha);
}

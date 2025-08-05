package com.cibertec.app.serviceImpl;

import com.cibertec.app.entity.Reserva;
import com.cibertec.app.repository.ReservaRepository;
import com.cibertec.app.service.ReservaService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservaServiceImpl implements ReservaService{
	@Autowired
    private ReservaRepository reservaRepository;

    @Override
    public void guardar(Reserva reserva) {
        reservaRepository.save(reserva);
    }

	@Override
	public boolean habitacionReservaEnRango(Long habitacionId, LocalDate entrada, LocalDate salida) {
		return  reservaRepository.existeReservaEnRango(habitacionId,entrada,salida);
	}

	@Override
	public List<Reserva> obtenerReservasPorUsuario(Long usuarioId) {
		// TODO Auto-generated method stub
		return reservaRepository.findByUsuarioId(usuarioId);
	}
	
	@Override
	public Reserva obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return reservaRepository.findById(id).orElse(null);
	}

	@Override
	public Reserva obtenerReservaConTodoPorId(Long id) {
		// TODO Auto-generated method stub
		return reservaRepository.obtenerReservaConTodoPorId(id);
	}
	
	//
	@Override
	public List<Reserva> listarTodos() {
	    return reservaRepository.findAll();
	}

	@Override
	public List<Reserva> listarTodasHabitaciones() {
	return reservaRepository.findAll();
	}
	

	/*@Override
	public List<String> obtenerFechasReservadas(Long habitacionId) {
		List<Reserva> reservas = reservaRepository.findByHabitacionId(habitacionId);
	    List<String> fechasReservadas = new ArrayList<>();

	    for (Reserva r : reservas) {
	        LocalDate fecha = r.getFechaEntrada();
	        while (!fecha.isAfter(r.getFechaSalida().minusDays(1))) {
	            fechasReservadas.add(fecha.toString()); // convierte a String en formato yyyy-MM-dd odea dia mes y año pe
	            fecha = fecha.plusDays(1);
	        }
	    }
		return fechasReservadas;
	}
*/
	
	//restriccion para que no se pueda reservar servicios si el cliente no ha reservado primero una habitacion
	public boolean usuarioTieneReservaElDia(Long usuarioId, LocalDate fecha) {
	    return reservaRepository.existeReservaParaFecha(usuarioId, fecha);
	}
}

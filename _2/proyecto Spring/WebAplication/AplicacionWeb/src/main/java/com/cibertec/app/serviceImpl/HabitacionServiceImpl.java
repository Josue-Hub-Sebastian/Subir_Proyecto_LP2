package com.cibertec.app.serviceImpl;

import com.cibertec.app.entity.Habitacion;
import com.cibertec.app.repository.HabitacionRepository;
import com.cibertec.app.service.HabitacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitacionServiceImpl implements HabitacionService{

	@Autowired 
	private HabitacionRepository habitacionRepository;

	

	@Override
	public Habitacion buscarporId(Long Id) {
		// TODO Auto-generated method stub
		return habitacionRepository.findById(Id).orElse(null);
	}



	@Override
	public List<Habitacion> buscarHabitaciones(Long tipoId, Integer personas) {
		// TODO Auto-generated method stub
		return habitacionRepository.buscarHabitaciones(tipoId,personas);
	}

	@Override
	public List<Habitacion> obtenerHabitacionesNoReservadas() {
	return habitacionRepository.obtenerHabitacionesNoReservadas();
	}
	@Override
	public List<Habitacion> obtenerHabitacionesReservadas() {
	return habitacionRepository.obtenerHabitacionesReservadas();
	}

	
}

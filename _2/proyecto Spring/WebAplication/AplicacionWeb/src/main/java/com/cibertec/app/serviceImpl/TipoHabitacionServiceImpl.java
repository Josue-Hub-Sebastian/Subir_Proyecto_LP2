package com.cibertec.app.serviceImpl;

import com.cibertec.app.entity.TipoHabitacion;
import com.cibertec.app.repository.TipoHabitacionRepository;
import com.cibertec.app.service.TipoHabitacionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoHabitacionServiceImpl implements TipoHabitacionService {

	@Autowired
	private TipoHabitacionRepository tipoHabitacionRepository;
	
	
	@Override
	public List<TipoHabitacion> listarTodos() {
		// TODO Auto-generated method stub
		return tipoHabitacionRepository.findAll();
	}

	
}

package com.cibertec.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface ReporteService {

	List<Object[]> obtenerReporteReservasDetallado();
    
	List<Object[]> obtenerReporteReservasPorHabitacion();
    
    List<Object[]> obtenerServiciosMasSolicitados();
    
    List<Object[]> obtenerResumenGeneral();
}

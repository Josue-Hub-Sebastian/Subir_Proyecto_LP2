package com.cibertec.app.serviceImpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cibertec.app.repository.ReporteRepository;
import com.cibertec.app.service.ReporteService;

@Service
public class ReporteServiceImpl implements ReporteService {

 
    @Autowired
    private ReporteRepository reporteRepository;
    

    @Override
    public List<Object[]> obtenerReporteReservasDetallado() {
        return reporteRepository.obtenerResumenPorFecha();
    }
    
    @Override
    public List<Object[]> obtenerReporteReservasPorHabitacion() {
        return reporteRepository.reporteReservasPorHabitacion();
    }
	
    @Override
    public List<Object[]> obtenerServiciosMasSolicitados() {
        return reporteRepository.reporteServiciosMasSolicitados();
    }
    
    @Override
    public List<Object[]> obtenerResumenGeneral() {
        return reporteRepository.obtenerResumenGeneral();
        
    }

}

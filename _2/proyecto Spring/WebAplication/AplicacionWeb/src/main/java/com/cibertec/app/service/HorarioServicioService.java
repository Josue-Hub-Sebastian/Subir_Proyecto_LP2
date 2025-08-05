package com.cibertec.app.service;

import com.cibertec.app.entity.HorarioServicio;
import java.time.LocalDate;
import java.util.List;

public interface HorarioServicioService {
    List<HorarioServicio> listarPorServicioYFecha(Long servicioId, LocalDate fecha);
    HorarioServicio buscarPorId(Long id);
    void actualizarEstado(Long id, String nuevoEstado);
	
    //
    List<HorarioServicio> listarTodos();

}

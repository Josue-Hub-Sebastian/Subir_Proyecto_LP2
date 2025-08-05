package com.cibertec.app.service;

import com.cibertec.app.entity.ReservaServicio;
import java.util.List;

public interface ReservaServicioService {
	List<ReservaServicio> listarPorReserva(Long reservaId);
    void guardar(ReservaServicio reservaServicio);
    boolean yaReservado(Long reservaId, Long horarioId);
    
    ///
    List<ReservaServicio> listarTodas();
    ReservaServicio buscarPorId(Long id);
    void eliminar(Long id);


}

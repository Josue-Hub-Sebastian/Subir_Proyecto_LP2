package com.cibertec.app.service;

import com.cibertec.app.entity.Servicio;
import java.util.List;

public interface ServicioService {
	List<Servicio> listarTodos();
    List<Servicio> listarPorTipo(Long tipoId);
    Servicio buscarPorId(Long id);
    
 
	
}

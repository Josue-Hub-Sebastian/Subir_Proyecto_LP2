package com.cibertec.app.serviceImpl;


import com.cibertec.app.entity.ReservaServicio;
import com.cibertec.app.repository.ReservaServicioRepository;
import com.cibertec.app.service.ReservaServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaServicioServiceImpl implements ReservaServicioService {

    @Autowired
    private ReservaServicioRepository repo;

    @Override
    public List<ReservaServicio> listarPorReserva(Long reservaId) {
        return repo.findByReservaId(reservaId);
    }

    @Override
    public void guardar(ReservaServicio reservaServicio) {
        repo.save(reservaServicio);
    }

	@Override
	public boolean yaReservado(Long reservaId, Long horarioId) {
		return repo.yaReservado(reservaId, horarioId);
	}
	
	////
	///@Override
public List<ReservaServicio> listarTodas() {
    return repo.findAll();
}

@Override
public ReservaServicio buscarPorId(Long id) {
    return repo.findById(id).orElse(null);
}

@Override
public void eliminar(Long id) {
    repo.deleteById(id);
}


    
    
}



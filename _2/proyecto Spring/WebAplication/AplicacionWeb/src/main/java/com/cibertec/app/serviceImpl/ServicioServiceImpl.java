package com.cibertec.app.serviceImpl;


import com.cibertec.app.entity.Servicio;
import com.cibertec.app.repository.ServicioRepository;

import com.cibertec.app.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository repo;
    
    @Override
    public List<Servicio> listarTodos() {
        return repo.findAll();
    }

    @Override
    public List<Servicio> listarPorTipo(Long tipoId) {
        return repo.findByTipoServicioId(tipoId);
    }

    @Override
    public Servicio buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }
    
 
    


	   
}


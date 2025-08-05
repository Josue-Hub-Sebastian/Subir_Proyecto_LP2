package com.cibertec.app.serviceImpl;

import com.cibertec.app.entity.TipoServicio;
import com.cibertec.app.repository.TipoServicioRepository;
import com.cibertec.app.service.TipoServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoServicioServiceImpl implements TipoServicioService {

    @Autowired
    private TipoServicioRepository repo;

    @Override
    public List<TipoServicio> listarTodos() {
        return repo.findAll();
    }
}

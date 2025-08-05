package com.cibertec.app.serviceImpl;

import com.cibertec.app.entity.HorarioServicio;
import com.cibertec.app.repository.HorarioServicioRepository;
import com.cibertec.app.service.HorarioServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HorarioServicioServiceImpl implements HorarioServicioService {

    @Autowired
    private HorarioServicioRepository repo;

    @Override
    public List<HorarioServicio> listarPorServicioYFecha(Long servicioId, LocalDate fecha) {
        //return repo.findByServicioIdAndFecha(servicioId, fecha);
    	List<HorarioServicio> lista = repo.findByServicioIdAndFecha(servicioId, fecha);
        System.out.println("🎯 Horarios encontrados: " + lista.size());
        return lista;
    }

    @Override
    public HorarioServicio buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void actualizarEstado(Long id, String nuevoEstado) {
        HorarioServicio h = buscarPorId(id);
        if (h != null) {
            h.setEstado(nuevoEstado);
            repo.save(h);
        }
    }
    @Override
    public List<HorarioServicio> listarTodos() {
        return repo.findAll();
    }


}

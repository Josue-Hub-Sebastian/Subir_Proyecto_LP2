package com.cibertec.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cibertec.app.entity.ReservaServicio;
import com.cibertec.app.service.HorarioServicioService;
import com.cibertec.app.service.ReservaService;
import com.cibertec.app.service.ReservaServicioService;

@Controller
@RequestMapping("/admin/reservas-servicios")

public class ReservaServicioAdminController {
	@Autowired
    private ReservaServicioService reservaServicioService;

    @Autowired
    private HorarioServicioService horarioServicioService;

    @Autowired
    private ReservaService reservaService;
    
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("reservaServicio", new ReservaServicio());
        model.addAttribute("reservas", reservaService.listarTodos());
        model.addAttribute("horarios", horarioServicioService.listarTodos());
        return "servicio/formulario_reserva_servicio";
    }


    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaServicioService.listarTodas());
        return "servicio/listar_reserva_servicio"; // ✅ correcto
// HTML a crear
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        ReservaServicio rs = reservaServicioService.buscarPorId(id);
        if (rs == null) {
            ra.addFlashAttribute("error", "La reserva de servicio no fue encontrada.");
            return "redirect:/admin/reservas-servicios";
        }

        model.addAttribute("reservaServicio", rs);
        model.addAttribute("reservas", reservaService.listarTodos());
        model.addAttribute("horarios", horarioServicioService.listarTodos());
        return "servicio/formulario_reserva_servicio";
    }


    

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute ReservaServicio reservaServicio, RedirectAttributes ra) {
        reservaServicioService.guardar(reservaServicio);
        ra.addFlashAttribute("mensaje", "Reserva de servicio guardada correctamente.");
        return "redirect:/admin/reservas-servicios";
    }	

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        ReservaServicio reserva = reservaServicioService.buscarPorId(id);
        
        if (reserva != null) {
            Long horarioId = reserva.getHorario().getId();
            horarioServicioService.actualizarEstado(horarioId, "DISPONIBLE");
            reservaServicioService.eliminar(id);

            ra.addFlashAttribute("mensaje", "Reserva eliminada y horario liberado.");
        } else {
            ra.addFlashAttribute("error", "No se encontró la reserva.");
        }

        return "redirect:/admin/reservas-servicios";
    }



}

package com.cibertec.app.controller;

import com.cibertec.app.entity.*;
import com.cibertec.app.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/servicios")
public class ReservaServicioController {
	@Autowired
    private TipoServicioService tipoServicioService;

    @Autowired
    private ServicioService servicioAdicionalService;

    @Autowired
    private HorarioServicioService horarioServicioService;

    @Autowired
    private ReservaServicioService reservaServicioAdicionalService;

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private UsuarioService usuarioService;

    // Mostrar tipos de servicios
    @GetMapping("/catalogo")
    public String mostrarTiposServicios(Model model) {
        model.addAttribute("tipos", tipoServicioService.listarTodos());
        return "servicio/catalogo_tipos"; // crear este HTML
    }

    // Ver servicios por tipo
    @GetMapping("/tipo/{id}")
    public String listarServiciosPorTipo(@PathVariable("id") Long tipoId, Model model) {
        model.addAttribute("servicios", servicioAdicionalService.listarPorTipo(tipoId));
        return "servicio/lista_servicios"; // crear este HTML
    }

 /*
    @GetMapping("/{servicioId}/horarios")
    public String verHorariosDisponibles(@PathVariable Long servicioId,
                                         @RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                                         Model model) {
        Servicio servicio = servicioAdicionalService.buscarPorId(servicioId);
        model.addAttribute("horarios", horarioServicioService.listarPorServicioYFecha(servicioId, fecha));
        model.addAttribute("servicio", servicio);
        model.addAttribute("fecha", fecha);
        model.addAttribute("tipoId", servicio.getTipoServicio().getId()); // ✅ importante
        return "servicio/horarios_disponibles"; // crear este HTML
    }

   */
    @GetMapping("/{servicioId}/horarios")
    public String verHorariosDisponibles(@PathVariable Long servicioId,
                                         @RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                                         Model model,
                                         Principal principal) {

        Servicio servicio = servicioAdicionalService.buscarPorId(servicioId);
        model.addAttribute("horarios", horarioServicioService.listarPorServicioYFecha(servicioId, fecha));
        model.addAttribute("servicio", servicio);
        model.addAttribute("fecha", fecha);
        model.addAttribute("tipoId", servicio.getTipoServicio().getId());

        // Agrega reservas solo si hay usuario autenticado
        if (principal != null) {
            Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
            List<Reserva> reservas = reservaService.obtenerReservasPorUsuario(usuario.getId());
            model.addAttribute("reservas", reservas);
        }

        return "servicio/horarios_disponibles";
    }

    
    
    
    @PostMapping("/reservar")
    public String reservarServicio(@RequestParam Long horarioId,
                                   @RequestParam int cantidad,
                                   @RequestParam(required = false) Long reservaId,
                                   Principal principal,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
        Reserva reserva;

        // Si se proporciona reservaId, validamos que la reserva exista y sea del usuario
        if (reservaId != null) {
            reserva = reservaService.obtenerPorId(reservaId);
            if (reserva == null || !reserva.getUsuario().getId().equals(usuario.getId())) {
                redirectAttributes.addFlashAttribute("error", "La reserva seleccionada no es válida.");
                return "redirect:/servicios/catalogo";
            }
        } else {
            // Si no se proporciona, buscamos la última reserva del usuario
            List<Reserva> reservas = reservaService.obtenerReservasPorUsuario(usuario.getId());
            if (reservas.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Debe tener una reserva de habitación antes de reservar un servicio.");
                return "redirect:/servicios/catalogo";
            }
            reserva = reservas.get(reservas.size() - 1);
        }

        HorarioServicio horario = horarioServicioService.buscarPorId(horarioId);
        if (horario == null || !"DISPONIBLE".equalsIgnoreCase(horario.getEstado())) {
            redirectAttributes.addFlashAttribute("error", "Horario no disponible.");
            return "redirect:/servicios/tipo/" + (horario != null ? horario.getServicio().getTipoServicio().getId() : "");
        }
        
        /* ---------- NUEVA VERIFICACIÓN ---------- */
        LocalDate diaServicio = horario.getFecha();
        if (!reservaService.usuarioTieneReservaElDia(usuario.getId(), diaServicio)) {
            redirectAttributes.addFlashAttribute("error",
                    "Debes tener una reserva de habitación activa para el " + diaServicio + ".");
            
            // ⬇️  Redirigir al listado de servicios del mismo tipo
            Long tipoId = horario.getServicio().getTipoServicio().getId();
            return "redirect:/servicios/tipo/" + tipoId;
        }
        /* ---------------------------------------- */

        boolean duplicado = reservaServicioAdicionalService.yaReservado(reserva.getId(), horario.getId());
        if (duplicado) {
            redirectAttributes.addFlashAttribute("error", "Ya reservaste este servicio para esa hora.");
            return "redirect:/servicios/tipo/" + horario.getServicio().getTipoServicio().getId();
        }

        double precioUnitario = horario.getServicio().getPrecio();
        double total = precioUnitario * cantidad;

        ReservaServicio reservaServicio = new ReservaServicio();
        reservaServicio.setReserva(reserva);
        reservaServicio.setHorario(horario);
        reservaServicio.setCantidad(cantidad);
        reservaServicio.setPrecioTotal(total);

        reservaServicioAdicionalService.guardar(reservaServicio);
        horarioServicioService.actualizarEstado(horarioId, "OCUPADO");

        redirectAttributes.addFlashAttribute("reservaExitosa", true);
        return "redirect:/servicios/tipo/" + horario.getServicio().getTipoServicio().getId();
    }


}

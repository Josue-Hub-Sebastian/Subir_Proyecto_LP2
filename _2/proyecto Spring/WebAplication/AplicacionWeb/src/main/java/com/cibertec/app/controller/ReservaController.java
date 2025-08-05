package com.cibertec.app.controller;

import com.cibertec.app.service.ThymeleafService;
import com.cibertec.app.service.PdfService;
import java.io.IOException;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.app.entity.Habitacion;
import com.cibertec.app.entity.Reserva;
import com.cibertec.app.entity.ReservaServicio;
import com.cibertec.app.entity.Usuario;
import com.cibertec.app.service.HabitacionService;
import com.cibertec.app.service.ReservaService;
import com.cibertec.app.service.TipoHabitacionService;
import com.cibertec.app.service.UsuarioService;

import java.security.Principal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;



@Controller
@RequestMapping("/reserva")
public class ReservaController {

    /*@Autowired
    private ReservaService reservaService;

    @GetMapping("/nueva")
    public String nuevaReserva(Model model) {
        model.addAttribute("reserva", new Reserva());
        return "reserva_hospedaje";
    }

    @PostMapping("/guardar")	
    public String guardarReserva(@ModelAttribute Reserva reserva) {
        reservaService.guardar(reserva);
        return "redirect:/reserva/confirmacion"; // ESTA LÍNEA CAMBIA
    }

    @GetMapping("/confirmacion")
    public String confirmar() {
        return "confirmacion"; // ESTA LÍNEA AGREGA LA VISTA
    }*/
	
	  @Autowired
	    private ReservaService reservaService;

	    @Autowired
	    private HabitacionService habitacionService;

	    @Autowired
	    private TipoHabitacionService tipoHabitacionService;

	    @Autowired
	    private UsuarioService usuarioService;
	    
	    @Autowired
	    private ThymeleafService thymeleafService;

	    @Autowired
	    private PdfService pdfService;


	    // Página de filtros y resultados
	    @GetMapping("/nueva")
	    public String mostrarFormularioBusqueda(Model model) {
	        model.addAttribute("tipos", tipoHabitacionService.listarTodos());
	        return "habitacion/reserva_hospedaje";
	    }

	    @PostMapping("/buscar")
	    public String procesarBusqueda(
	            @RequestParam("tipoId") Long tipoId,
	            @RequestParam("personas") int personas,
	            Model model) {
	    	
	    	 System.out.println("Habitaciones encontradas: " + habitacionService.buscarHabitaciones(tipoId, personas));  // oe llegara vacio
	    	 // hay datos solo que me equivoque en el html crj
	    	
	        List<Habitacion> disponibles = habitacionService.buscarHabitaciones(tipoId, personas);
	        model.addAttribute("habitaciones", disponibles);
	        model.addAttribute("tipos", tipoHabitacionService.listarTodos());
	        model.addAttribute("personas", personas);
	        model.addAttribute("tipoId", tipoId);
	        return "habitacion/reserva_hospedaje";
	    }

	   /*
	    @GetMapping("/reservar/{id}")
	    public String confirmarReserva(@PathVariable("id") Long id, Model model) {
	        Habitacion habitacion = habitacionService.buscarporId(id);
	        model.addAttribute("habitacion", habitacion);
	        model.addAttribute("reserva", new Reserva());
	        return "habitacion/reserva_habitacionConfirmar";
	    }
*/
	    // Guardar reserva
	    @PostMapping("/guardar")
	    public String guardarReserva(@ModelAttribute Reserva reserva, Principal principal, Model model) {
	        Habitacion hab = habitacionService.buscarporId(reserva.getHabitacion().getId());

	        LocalDate hoy = LocalDate.now();
	        if (reserva.getFechaEntrada().isBefore(hoy) || !reserva.getFechaSalida().isAfter(reserva.getFechaEntrada())) {
	            model.addAttribute("error", "Fechas inválidas");
	            model.addAttribute("habitacion", hab);
	            return "habitacion/reserva_habitacionConfirmar";
	        }
	        //calculalacantidaddediaspapus
	        //y el juego de Chrono devuelve la cantidad de dias entre fechas uwu
	        long dias = ChronoUnit.DAYS.between(reserva.getFechaEntrada(), reserva.getFechaSalida());
	        reserva.setTotal(dias * hab.getPrecioDia());

	        Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
	        reserva.setUsuario(usuario);
	        reserva.setHabitacion(hab);
	        // reserva.setNumeroPersonas(hab.getMaxPersonas());//cantidad dicha


	        boolean yaReservada = reservaService.habitacionReservaEnRango(
	                hab.getId(), reserva.getFechaEntrada(), reserva.getFechaSalida()
	        );

	        if (yaReservada) {
	            model.addAttribute("error", "La habitación ya está reservada en ese rango de fechas.");
	            model.addAttribute("habitacion", hab);
	            return "habitacion/reserva_habitacionConfirmar";
	        }

	        reservaService.guardar(reserva);
	        return "redirect:/menu"; // Puedes cambiar esto si deseas ir a otra página
	    }
	    
	    @GetMapping("/mis-reservas")
	    public String verMisReservas(Model model, Principal principal) {
	        Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
	        List<Reserva> reservas = reservaService.obtenerReservasPorUsuario(usuario.getId());
	        model.addAttribute("reservas", reservas);
	        return "habitacion/reserva_habitacion_historial_cliente";
	    }
	    
	    // Página de confirmación de reserva (con fechas)
	    @GetMapping("/reservar/{id}")
	    public String confirmarReserva(@PathVariable("id") Long id,
	                                    @RequestParam("personas") int personas,
	                                    Model model) {
	        Habitacion habitacion = habitacionService.buscarporId(id);
	        Reserva reserva = new Reserva();
	        reserva.setNumeroPersonas(personas); // aqui

	        model.addAttribute("habitacion", habitacion);
	        model.addAttribute("reserva", reserva); // con numeroPersonas seteado
	        return "habitacion/reserva_habitacionConfirmar";
	    }

	    
	    
		@GetMapping("/{id}/exportar/pdf")
	public void exportarReservaIndividualPdf(@PathVariable Long id, HttpServletResponse response) throws IOException {
	    Reserva reserva = reservaService.obtenerReservaConTodoPorId(id);

	    if (reserva == null) {
	        response.sendError(HttpServletResponse.SC_NOT_FOUND, "Reserva no encontrada.");
	        return;
	    }

	    double totalServicios = 0.0;
	    if (reserva.getListaReservaServicios() != null) {
	        // 👉 AQUI formateamos la hora en texto para que Thymeleaf PDF no falle
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");

	        for (ReservaServicio rs : reserva.getListaReservaServicios()) {
	            String horaInicio = rs.getHorario().getHoraInicio().format(formatter);
	            String horaFin = rs.getHorario().getHoraFin().format(formatter);
	            rs.setHoraTextoBonita(horaInicio + " - " + horaFin);
	        }

	        totalServicios = reserva.getListaReservaServicios().stream()
	            .mapToDouble(rs -> rs.getPrecioTotal())
	            .sum();
	    }

	    double totalGeneral = reserva.getTotal() + totalServicios;

	    Map<String, Object> model = new HashMap<>();
	    model.put("reserva", reserva);
	    model.put("totalServicios", totalServicios);
	    model.put("totalGeneral", totalGeneral);

	    String html = thymeleafService.renderHtml("habitacion/plantilla_pdf", model);
	    byte[] pdfBytes = pdfService.generarPdfDesdeHtml(html);

	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition", "attachment; filename=Reserva_" + id + ".pdf");
	    response.getOutputStream().write(pdfBytes);
	    response.getOutputStream().flush();
	}

	    
	}


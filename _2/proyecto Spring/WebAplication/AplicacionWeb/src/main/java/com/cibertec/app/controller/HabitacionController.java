package com.cibertec.app.controller;
import com.cibertec.app.entity.Habitacion;
import com.cibertec.app.entity.Reserva;
import com.cibertec.app.service.HabitacionService;
import com.cibertec.app.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HabitacionController {
@Autowired
private HabitacionService habitacionService;
@Autowired
private ReservaService reservaService;
@GetMapping("/habitacion/listadoHabitaciones")
public String mostrarHabitaciones(Model model) {
	
	List<Habitacion> reservadas = habitacionService.obtenerHabitacionesReservadas();
	List<Habitacion> noReservadas =	habitacionService.obtenerHabitacionesNoReservadas();
	List<Reserva> reservas = reservaService.listarTodasHabitaciones(); 
	
		model.addAttribute("reservadas", reservadas);
		model.addAttribute("noReservadas", noReservadas);
		model.addAttribute("reservas", reservas);
	
		return "habitacion/listadoHabitaciones";

}
}
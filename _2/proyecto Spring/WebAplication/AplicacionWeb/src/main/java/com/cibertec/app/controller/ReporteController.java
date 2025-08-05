package com.cibertec.app.controller;

import com.cibertec.app.service.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    @GetMapping("/reportes")
    public String mostrarMenuReportes() {
        return "reportes/reportes"; 
    }

    
    @GetMapping("/reportes/reservas_detalladas")
    public String mostrarReporteDetallado(Model model) {
        List<Object[]> reporte = reporteService.obtenerReporteReservasDetallado(); //llama al metodo
        model.addAttribute("reporte", reporte); //resultados se agregan al modelo
        return "reportes/reservas_detalladas"; // devuelve la vista
    }
    
    
    @GetMapping("/reportes/reservas_por_habitacion")
    public String mostrarReportePorHabitacion(Model model) {
        List<Object[]> reporte = reporteService.obtenerReporteReservasPorHabitacion();
        model.addAttribute("reporte", reporte);
        return "reportes/reservas_por_habitacion";
    }



    @GetMapping("/reportes/reporte_servicios")
    public String mostrarReporteServicios(Model model) {
        List<Object[]> reporte = reporteService.obtenerServiciosMasSolicitados(); //obtiene listado desde el service

        List<String> nombres = new ArrayList<>(); //crea 2 listas
        List<Integer> cantidades = new ArrayList<>(); 

        for (Object[] fila : reporte) {					//recorre la lista reporte de la base datos
            nombres.add((String) fila[0]);				//posiciones fijas
            cantidades.add(((Number) fila[1]).intValue());
        }

        model.addAttribute("reporte", reporte); //mandamos datos del controlador a la vista
        model.addAttribute("nombres", nombres);
        model.addAttribute("cantidades", cantidades);

        return "reportes/reporte_servicios";
    }

    
    @GetMapping("/reportes/reporte_general")
    public String mostrarReporteGeneral(Model model) {
        var datos = reporteService.obtenerResumenGeneral(); //de la consulta obtiene un objeto
        if (!datos.isEmpty()) { //verificamos si hay datos disponibles
            Object[] resumen = datos.get(0); //obtiene la primera fila y se almacena 
            model.addAttribute("totalReservas", resumen[0]);
            model.addAttribute("totalServiciosReservados", resumen[1]); //se manda los datos
            model.addAttribute("totalHabitaciones", resumen[2]);
            model.addAttribute("totalServicios", resumen[3]);
            model.addAttribute("totalIngresosReservas", resumen[4]);
            model.addAttribute("totalIngresosServicios", resumen[5]);
            model.addAttribute("totalUsuarios", resumen[6]);
        }
        return "reportes/reporte_general"; //devuelve la vista
    }

    
    
    
    
}

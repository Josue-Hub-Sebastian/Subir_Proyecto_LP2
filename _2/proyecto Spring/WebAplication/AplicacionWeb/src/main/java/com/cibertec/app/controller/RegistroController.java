package com.cibertec.app.controller;

import com.cibertec.app.entity.Rol;
import com.cibertec.app.entity.Usuario;
import com.cibertec.app.repository.RolRepository;
import com.cibertec.app.repository.UsuarioRepository;
import com.cibertec.app.service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Set;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private RolRepository rolRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioService userService;
    
    @GetMapping("/registro")
    public String mostrarFormularioRegistro() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(
    		@RequestParam("nombre") String nombre,
    	    @RequestParam("apellidos") String apellidos,
    	    //@RequestParam("edad") Integer edad,
    	    @RequestParam("dni") String dni,
    	    @RequestParam("correo") String correo,
    	    @RequestParam("telefono") String telefono,
    	    @RequestParam("username") String username,
    	    @RequestParam("password") String password,
            Model model) {

        try {
            if (userService.buscarPorUsername(username) != null) {
                model.addAttribute("error", "El usuario ya existe");
                return "registro";
            }

            Usuario nuevo = new Usuario();
            nuevo.setNombre(nombre);
            nuevo.setApellidos(apellidos);
            //nuevo.setEdad(edad);
            nuevo.setDni(dni);
            nuevo.setCorreo(correo);
            nuevo.setTelefono(telefono);
            nuevo.setUsername(username);
            nuevo.setPassword(password); // SIN encriptar

            Rol rolCliente = rolRepo.findByNombre("ROLE_CLIENTE")
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

            nuevo.setRoles(Set.of(rolCliente));
            userService.guardar(nuevo);

            model.addAttribute("registroExitoso", true);
            return "registro";

        } catch (Exception e) {
            e.printStackTrace(); // muestra en consola el error real
            model.addAttribute("error", "Error al registrar: " + e.getMessage());
            return "registro";
        }
    }
}

package com.cibertec.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cibertec.app.entity.Usuario;

import com.cibertec.app.service.UsuarioService;

@Controller
public class PerfilController {
	
	@Autowired
    private UsuarioService usuarioService;
	
	@GetMapping("/perfil")
	public String verPerfil(Model model, Authentication auth) {
	    String username = auth.getName(); // obtiene el username (ej: "admin")

	    Usuario usuario = usuarioService.buscarPorUsername(username);

	    model.addAttribute("usuario", usuario);
	    return "perfil"; // vista perfil.html
	}
}

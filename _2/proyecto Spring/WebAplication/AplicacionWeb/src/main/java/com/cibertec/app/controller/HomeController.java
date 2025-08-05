package com.cibertec.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/menu";
    }

    @GetMapping("/menu")
    public String menu(Model model, Authentication auth) {
        String rol = auth.getAuthorities().stream()
                .map(Object::toString)
                .findFirst()
                .orElse("ROLE_CLIENTE");

        model.addAttribute("rol", rol);
        return "menu";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
package com.biblioteca.akuntachota.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;

@Controller
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @RequestParam(value = "registered", required = false) String registered,
            Model model) {
        
        if (error != null) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            logger.warn("Intento de login fallido");
        }
        
        if (logout != null) {
            model.addAttribute("message", "Has cerrado sesión exitosamente");
            logger.info("Usuario cerró sesión");
        }
        
        if (registered != null) {
            model.addAttribute("message", "Registro exitoso. Ahora puedes iniciar sesión.");
        }
        
        return "login";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/catalogo";
    }

    // CAMBIADO: De "/dashboard" a "/redirect-dashboard"
    @GetMapping("/redirect-dashboard")
    public String redirectToDashboard(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }
        
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        
        logger.info("Redirigiendo dashboard para usuario: {} - Authorities: {}", 
                   authentication.getName(), authorities);
        
        if (authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin/dashboard";
        } else if (authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_BIBLIOTECARIO"))) {
            return "redirect:/bibliotecario/dashboard";
        } else {
            return "redirect:/usuario/dashboard";
        }
    }

    @GetMapping("/access-denied")
    public String accessDenied(Authentication authentication, Model model) {
        if (authentication != null) {
            logger.warn("Acceso denegado para usuario: {} - Authorities: {}", 
                       authentication.getName(), authentication.getAuthorities());
            model.addAttribute("username", authentication.getName());
        }
        return "acceso-denegado";
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro";
    }
}
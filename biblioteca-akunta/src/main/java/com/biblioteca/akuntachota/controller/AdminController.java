package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.service.LibroService;
import com.biblioteca.akuntachota.service.PrestamoService;
import com.biblioteca.akuntachota.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private LibroService libroService;

    @Autowired
    private PrestamoService prestamoService;

    // NUEVO: Agregar dashboard para admin
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long totalUsuarios = usuarioService.countTotalUsuarios();
        long usuariosActivos = usuarioService.countUsuariosActivos();
        long totalLibros = libroService.countTotalLibros();
        long librosDisponibles = libroService.countLibrosDisponibles();
        long prestamosActivos = prestamoService.contarPrestamosActivos();
        long prestamosVencidos = prestamoService.contarPrestamosVencidos();
        double totalMultas = prestamoService.calcularTotalMultasPendientes();
        
        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("usuariosActivos", usuariosActivos);
        model.addAttribute("totalLibros", totalLibros);
        model.addAttribute("librosDisponibles", librosDisponibles);
        model.addAttribute("prestamosActivos", prestamosActivos);
        model.addAttribute("prestamosVencidos", prestamosVencidos);
        model.addAttribute("totalMultas", totalMultas);
        
        return "admin/dashboard";
    }

    @GetMapping("/usuarios")
    public String gestionUsuarios(Model model) {
        model.addAttribute("title", "Gestión de Usuarios");
        return "admin/usuarios";
    }

    @GetMapping("/reportes")
    public String reportes(Model model) {
        model.addAttribute("title", "Reportes y Estadísticas");
        return "admin/reportes";
    }

    @GetMapping("/configuracion")
    public String configuracion(Model model) {
        model.addAttribute("title", "Configuración del Sistema");
        return "admin/configuracion";
    }
}
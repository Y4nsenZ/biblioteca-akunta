package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.service.LibroService;
import com.biblioteca.akuntachota.service.PrestamoService;
import com.biblioteca.akuntachota.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PrestamoService prestamoService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // CORREGIDO: Usar count() para el total de usuarios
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
        
        return "dashboard";
    }

    // ELIMINADO: Este método causaba conflicto con AuthController
    // @GetMapping("/")
    // public String home() {
    //     return "redirect:/dashboard";
    // }
}
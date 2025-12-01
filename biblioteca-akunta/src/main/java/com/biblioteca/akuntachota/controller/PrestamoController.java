package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.model.Libro;
import com.biblioteca.akuntachota.model.Prestamo;
import com.biblioteca.akuntachota.model.Usuario;
import com.biblioteca.akuntachota.service.LibroService;
import com.biblioteca.akuntachota.service.PrestamoService;
import com.biblioteca.akuntachota.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @Autowired
    private LibroService libroService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarPrestamos(Model model) {
        List<Prestamo> prestamos = prestamoService.findAll();
        model.addAttribute("prestamos", prestamos);
        return "prestamos/list";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCreacion(
            @RequestParam(required = false) Long libroId,
            Model model) {
        
        Prestamo prestamo = new Prestamo();
        
        // Si se proporciona un libroId, establecerlo en el préstamo
        if (libroId != null) {
            Optional<Libro> libro = libroService.findById(libroId);
            libro.ifPresent(prestamo::setLibro);
        }
        
        // CORREGIDO: Usar findByActivoTrue() en lugar de findByEsActivoTrue()
        List<Usuario> usuarios = usuarioService.findByActivoTrue();
        List<Libro> libros = libroService.findLibrosDisponibles();
        
        model.addAttribute("prestamo", prestamo);
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("libros", libros);
        
        return "prestamos/form";
    }

    @PostMapping("/crear")
    public String crearPrestamo(@ModelAttribute Prestamo prestamo) {
        prestamo.setFechaPrestamo(LocalDateTime.now());
        prestamoService.crearPrestamo(prestamo);
        return "redirect:/prestamos";
    }

    @GetMapping("/devolver/{id}")
    public String devolverPrestamo(@PathVariable Long id) {
        prestamoService.devolverPrestamo(id);
        return "redirect:/prestamos";
    }

    @GetMapping("/renovar/{id}")
    public String renovarPrestamo(@PathVariable Long id) {
        prestamoService.renovarPrestamo(id, 14); // Renovar por 14 días
        return "redirect:/prestamos";
    }

    @GetMapping("/{id}")
    public String verPrestamo(@PathVariable Long id, Model model) {
        Optional<Prestamo> prestamo = prestamoService.findById(id);
        if (prestamo.isEmpty()) {
            return "redirect:/prestamos";
        }
        model.addAttribute("prestamo", prestamo.get());
        return "prestamos/detalle";
    }
}
package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.model.Libro;
import com.biblioteca.akuntachota.model.Usuario;
import com.biblioteca.akuntachota.service.LibroService;
import com.biblioteca.akuntachota.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/bibliotecario")
public class BibliotecarioController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // CORREGIDO: Usar findByActivoTrue() en lugar de findByEsActivoTrue()
        List<Usuario> usuariosActivos = usuarioService.findByActivoTrue();
        List<Libro> librosDisponibles = libroService.findLibrosDisponibles();
        List<Libro> librosMasPrestados = libroService.findLibrosMasPrestados();
        
        model.addAttribute("usuariosActivos", usuariosActivos.size());
        model.addAttribute("librosDisponibles", librosDisponibles.size());
        model.addAttribute("librosMasPrestados", librosMasPrestados);
        
        return "bibliotecario/dashboard";
    }
}
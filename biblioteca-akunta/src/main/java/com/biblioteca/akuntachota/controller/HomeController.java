package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private LibroService libroService;

    @GetMapping("/catalogo")
    public String catalogo(Model model) {
        model.addAttribute("libros", libroService.findLibrosDisponibles());
        model.addAttribute("title", "Catálogo de Libros");
        return "catalogo";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "Acerca de la Biblioteca");
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contacto");
        return "contact";
    }
}
package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.model.Libro;
import com.biblioteca.akuntachota.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public String listarLibros(Model model) {
        List<Libro> libros = libroService.findAll();
        model.addAttribute("libros", libros);
        model.addAttribute("title", "Catálogo de Libros");
        return "libros/lista";
    }

    @GetMapping("/catalogo")
    public String catalogoPublico(Model model) {
        List<Libro> libros = libroService.findLibrosDisponibles();
        model.addAttribute("libros", libros);
        model.addAttribute("title", "Catálogo de Libros Disponibles");
        return "libros/catalogo";
    }

    @GetMapping("/buscar")
    public String buscarLibros(@RequestParam("q") String query, Model model) {
        List<Libro> resultados = libroService.findByTituloContaining(query);
        model.addAttribute("libros", resultados);
        model.addAttribute("query", query);
        model.addAttribute("title", "Resultados de búsqueda: " + query);
        return "libros/resultados-busqueda";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoLibro(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("title", "Nuevo Libro");
        return "libros/formulario";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute Libro libro, RedirectAttributes redirectAttributes) {
        try {
            libroService.save(libro);
            redirectAttributes.addFlashAttribute("success", "Libro guardado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al guardar el libro: " + e.getMessage());
        }
        return "redirect:/libros";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarLibro(@PathVariable Long id, Model model) {
        Optional<Libro> libro = libroService.findById(id);
        if (libro.isPresent()) {
            model.addAttribute("libro", libro.get());
            model.addAttribute("title", "Editar Libro");
            return "libros/formulario";
        } else {
            return "redirect:/libros";
        }
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            libroService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Libro eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar el libro: " + e.getMessage());
        }
        return "redirect:/libros";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalleLibro(@PathVariable Long id, Model model) {
        Optional<Libro> libro = libroService.findById(id);
        if (libro.isPresent()) {
            model.addAttribute("libro", libro.get());
            model.addAttribute("title", "Detalle del Libro");
            return "libros/detalle";
        } else {
            return "redirect:/libros";
        }
    }
}
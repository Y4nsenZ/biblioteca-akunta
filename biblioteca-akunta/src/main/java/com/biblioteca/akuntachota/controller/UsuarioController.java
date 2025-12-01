package com.biblioteca.akuntachota.controller;

import com.biblioteca.akuntachota.model.Prestamo;
import com.biblioteca.akuntachota.model.Usuario;
import com.biblioteca.akuntachota.service.LibroService;
import com.biblioteca.akuntachota.service.PrestamoService;
import com.biblioteca.akuntachota.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private LibroService libroService;

    @Autowired
    private PrestamoService prestamoService;

    // NUEVO: Dashboard para usuarios normales
    @GetMapping("/dashboard")
    public String usuarioDashboard(Model model) {
        // Obtener el usuario actualmente autenticado
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        Optional<Usuario> usuarioOpt = usuarioService.findByEmail(username);
        
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            
            // Obtener préstamos activos del usuario (usando método existente)
            List<Prestamo> prestamosActivos = prestamoService.findByUsuarioId(usuario.getId());
            
            long totalLibrosDisponibles = libroService.countLibrosDisponibles();
            double multasPendientes = 0.0; // Valor temporal hasta implementar el método
            
            model.addAttribute("usuario", usuario);
            model.addAttribute("prestamosActivos", prestamosActivos);
            model.addAttribute("historialPrestamos", List.of()); // Lista vacía temporal
            model.addAttribute("totalLibrosDisponibles", totalLibrosDisponibles);
            model.addAttribute("multasPendientes", multasPendientes);
        }
        
        return "usuario/dashboard";
    }

    @GetMapping
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.findAll();
        model.addAttribute("usuarios", usuarios);
        return "usuarios/list";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", Usuario.Rol.values());
        return "usuarios/form";
    }

    @PostMapping("/crear")
    public String crearUsuario(@ModelAttribute Usuario usuario) {
        usuarioService.crearUsuario(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Optional<Usuario> usuario = usuarioService.findById(id);
        if (usuario.isEmpty()) {
            return "redirect:/usuarios";
        }
        model.addAttribute("usuario", usuario.get());
        model.addAttribute("roles", Usuario.Rol.values());
        return "usuarios/form";
    }

    @PostMapping("/editar/{id}")
    public String actualizarUsuario(@PathVariable Long id, @ModelAttribute Usuario usuario) {
        usuarioService.actualizarUsuario(id, usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioService.deleteById(id);
        return "redirect:/usuarios";
    }

    @GetMapping("/desactivar/{id}")
    public String desactivarUsuario(@PathVariable Long id) {
        usuarioService.desactivarUsuario(id);
        return "redirect:/usuarios";
    }

    @GetMapping("/activar/{id}")
    public String activarUsuario(@PathVariable Long id) {
        usuarioService.activarUsuario(id);
        return "redirect:/usuarios";
    }

    @GetMapping("/{id}")
    public String verUsuario(@PathVariable Long id, Model model) {
        Optional<Usuario> usuario = usuarioService.findById(id);
        if (usuario.isEmpty()) {
            return "redirect:/usuarios";
        }
        model.addAttribute("usuario", usuario.get());
        return "usuarios/detalle";
    }

    @GetMapping("/buscar")
    public String buscarUsuarios(@RequestParam String nombre, Model model) {
        List<Usuario> usuarios = usuarioService.findByNombreContaining(nombre);
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("terminoBusqueda", nombre);
        return "usuarios/list";
    }
}
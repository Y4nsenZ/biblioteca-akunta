package com.biblioteca.akuntachota.service.impl;

import com.biblioteca.akuntachota.model.Usuario;
import com.biblioteca.akuntachota.repository.UsuarioRepository;
import com.biblioteca.akuntachota.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setFechaCreacion(LocalDateTime.now());
        }
        usuario.setFechaActualizacion(LocalDateTime.now());
        return usuarioRepository.save(usuario);
    }

    @Override
    public void deleteById(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    @Override
    public List<Usuario> findByNombreContaining(String nombre) {
        return usuarioRepository.findByNombreContaining(nombre);
    }

    @Override
    public List<Usuario> findByActivoTrue() {
        return usuarioRepository.findByActivoTrue();
    }

    // MÉTODO NUEVO: findByEsActivoTrue
    public List<Usuario> findByEsActivoTrue() {
        return usuarioRepository.findByActivoTrue();
    }

    @Override
    public List<Usuario> findByRol(Usuario.Rol rol) {
        return usuarioRepository.findByRol(rol);
    }

    @Override
    public long countUsuariosActivos() {
        return usuarioRepository.countUsuariosActivos();
    }

    // MÉTODO NUEVO: countTotalUsuarios
    @Override
    public long countTotalUsuarios() {
        return usuarioRepository.count();
    }

    @Override
    public long countByRol(Usuario.Rol rol) {
        return usuarioRepository.countByRol(rol);
    }

    @Override
    public Usuario crearUsuario(Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("Ya existe un usuario con ese email");
        }
        
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setActivo(true);
        usuario.setFechaCreacion(LocalDateTime.now());
        usuario.setFechaActualizacion(LocalDateTime.now());
        
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario actualizarUsuario(Long id, Usuario usuario) {
        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
        if (usuarioExistente.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        
        Usuario usuarioActual = usuarioExistente.get();
        usuarioActual.setNombre(usuario.getNombre());
        usuarioActual.setApellido(usuario.getApellido());
        
        if (usuario.getActivo() != null) {
            usuarioActual.setActivo(usuario.getActivo());
        }
        
        if (usuario.getRol() != null) {
            usuarioActual.setRol(usuario.getRol());
        }
        
        usuarioActual.setFechaActualizacion(LocalDateTime.now());
        
        return usuarioRepository.save(usuarioActual);
    }

    @Override
    public void desactivarUsuario(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent()) {
            Usuario usuarioActual = usuario.get();
            usuarioActual.setActivo(false);
            usuarioActual.setFechaActualizacion(LocalDateTime.now());
            usuarioRepository.save(usuarioActual);
        }
    }

    @Override
    public void activarUsuario(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent()) {
            Usuario usuarioActual = usuario.get();
            usuarioActual.setActivo(true);
            usuarioActual.setFechaActualizacion(LocalDateTime.now());
            usuarioRepository.save(usuarioActual);
        }
    }

    @Override
    public boolean validarCredenciales(String email, String password) {
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        return usuario.isPresent() && 
               usuario.get().getActivo() && 
               passwordEncoder.matches(password, usuario.get().getPassword());
    }
}
package com.biblioteca.akuntachota.service;

import com.biblioteca.akuntachota.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    
    List<Usuario> findAll();
    
    Optional<Usuario> findById(Long id);
    
    Usuario save(Usuario usuario);
    
    void deleteById(Long id);
    
    Optional<Usuario> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<Usuario> findByNombreContaining(String nombre);
    
    List<Usuario> findByActivoTrue();
    
    // MÉTODO CORREGIDO: findByEsActivoTrue (alias para findByActivoTrue)
    default List<Usuario> findByEsActivoTrue() {
        return findByActivoTrue();
    }
    
    List<Usuario> findByRol(Usuario.Rol rol);
    
    long countUsuariosActivos();
    
    // MÉTODO NUEVO: countTotalUsuarios
    long countTotalUsuarios();
    
    long countByRol(Usuario.Rol rol);
    
    Usuario crearUsuario(Usuario usuario);
    
    Usuario actualizarUsuario(Long id, Usuario usuario);
    
    void desactivarUsuario(Long id);
    
    void activarUsuario(Long id);
    
    boolean validarCredenciales(String email, String password);
}
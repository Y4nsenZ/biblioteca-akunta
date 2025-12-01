package com.biblioteca.akuntachota.repository;

import com.biblioteca.akuntachota.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    Optional<Usuario> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<Usuario> findByActivoTrue();
    
    List<Usuario> findByActivoFalse();
    
    // CORREGIDO: Usar Usuario.Rol en lugar de Usuario.Rollsquario
    List<Usuario> findByRol(Usuario.Rol rol);
    
    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.activo = true")
    long countUsuariosActivos();
    
    @Query("SELECT u FROM Usuario u WHERE u.nombre LIKE %:nombre% OR u.apellido LIKE %:nombre%")
    List<Usuario> findByNombreContaining(@Param("nombre") String nombre);
    
    // CORREGIDO: Usar Usuario.Rol en lugar de Usuario.Rollsquario
    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.rol = :rol")
    long countByRol(@Param("rol") Usuario.Rol rol);
}
package com.biblioteca.akuntachota.repository;

import com.biblioteca.akuntachota.model.Prestamo;
import com.biblioteca.akuntachota.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    // MÉTODOS CORREGIDOS: Usar EstadoPrestamo (Enum) en lugar de String
    List<Prestamo> findByEstado(Prestamo.EstadoPrestamo estado);
    
    List<Prestamo> findByUsuarioId(Long usuarioId);
    
    List<Prestamo> findByMultaGreaterThan(Double multa);
    
    @Query("SELECT p FROM Prestamo p WHERE p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.ACTIVO AND p.fechaDevolucionPrevista < CURRENT_TIMESTAMP")
    List<Prestamo> findPrestamosVencidos();
    
    @Query("SELECT COUNT(p) FROM Prestamo p WHERE p.usuario.id = :usuarioId AND p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.ACTIVO")
    long countPrestamosActivosByUsuario(@Param("usuarioId") Long usuarioId);
    
    @Query("SELECT COUNT(p) FROM Prestamo p WHERE p.estado = :estado")
    long countByEstado(@Param("estado") Prestamo.EstadoPrestamo estado);
    
    @Query("SELECT COUNT(p) FROM Prestamo p WHERE p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.ACTIVO AND p.fechaDevolucionPrevista < CURRENT_TIMESTAMP")
    long countPrestamosVencidos();
    
    @Query("SELECT p FROM Prestamo p WHERE p.libro.id = :libroId AND p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.ACTIVO")
    List<Prestamo> findPrestamosActivosByLibro(@Param("libroId") Long libroId);

    @Query("SELECT p FROM Prestamo p WHERE p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.DEVUELTO")
    List<Prestamo> findByEstadoDevuelto();

    // MÉTODOS CORREGIDOS:
    
    // Buscar préstamos por usuario y estado
    @Query("SELECT p FROM Prestamo p WHERE p.usuario = :usuario AND p.estado = :estado")
    List<Prestamo> findByUsuarioAndEstado(@Param("usuario") Usuario usuario, @Param("estado") Prestamo.EstadoPrestamo estado);
    
    // Buscar historial de préstamos de un usuario ordenado por fecha descendente
    @Query("SELECT p FROM Prestamo p WHERE p.usuario = :usuario ORDER BY p.fechaPrestamo DESC")
    List<Prestamo> findByUsuarioOrderByFechaPrestamoDesc(@Param("usuario") Usuario usuario);
    
    // Buscar préstamos de un usuario con multa mayor a un valor
    @Query("SELECT p FROM Prestamo p WHERE p.usuario = :usuario AND p.multa > :multa")
    List<Prestamo> findByUsuarioAndMultaGreaterThan(@Param("usuario") Usuario usuario, @Param("multa") Double multa);
    
    // Buscar préstamos activos por usuario (conveniencia)
    @Query("SELECT p FROM Prestamo p WHERE p.usuario.id = :usuarioId AND p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.ACTIVO")
    List<Prestamo> findPrestamosActivosByUsuarioId(@Param("usuarioId") Long usuarioId);
    
    // Buscar préstamos devueltos por usuario
    @Query("SELECT p FROM Prestamo p WHERE p.usuario.id = :usuarioId AND p.estado = com.biblioteca.akuntachota.model.Prestamo$EstadoPrestamo.DEVUELTO ORDER BY p.fechaDevolucionReal DESC")
    List<Prestamo> findHistorialByUsuarioId(@Param("usuarioId") Long usuarioId);
}
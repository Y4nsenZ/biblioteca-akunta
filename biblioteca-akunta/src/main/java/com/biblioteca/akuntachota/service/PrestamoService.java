package com.biblioteca.akuntachota.service;

import com.biblioteca.akuntachota.model.Prestamo;
import com.biblioteca.akuntachota.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface PrestamoService {
    List<Prestamo> findAll();
    Optional<Prestamo> findById(Long id);
    List<Prestamo> findPrestamosActivos();
    List<Prestamo> findPrestamosVencidos();
    List<Prestamo> findByUsuarioId(Long usuarioId);
    Prestamo crearPrestamo(Prestamo prestamo);
    Prestamo devolverPrestamo(Long prestamoId);
    Prestamo renovarPrestamo(Long prestamoId, int dias);
    boolean puedeRealizarPrestamo(Usuario usuario);
    long contarPrestamosActivos();
    long contarPrestamosVencidos();
    double calcularTotalMultasPendientes();
    
    // NUEVOS MÉTODOS AGREGADOS:
    List<Prestamo> findPrestamosActivosByUsuario(Usuario usuario);
    List<Prestamo> findHistorialByUsuario(Usuario usuario);
    double calcularMultasPendientesByUsuario(Usuario usuario);
}
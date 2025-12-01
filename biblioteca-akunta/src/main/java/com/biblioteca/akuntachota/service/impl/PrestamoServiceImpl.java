package com.biblioteca.akuntachota.service.impl;

import com.biblioteca.akuntachota.model.Libro;
import com.biblioteca.akuntachota.model.Prestamo;
import com.biblioteca.akuntachota.model.Usuario;
import com.biblioteca.akuntachota.repository.PrestamoRepository;
import com.biblioteca.akuntachota.service.LibroService;
import com.biblioteca.akuntachota.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PrestamoServiceImpl implements PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private LibroService libroService;

    private static final int DIAS_PRESTAMO = 14;
    private static final int MAX_PRESTAMOS_ACTIVOS = 3;

    @Override
    public List<Prestamo> findAll() {
        return prestamoRepository.findAll();
    }

    @Override
    public Optional<Prestamo> findById(Long id) {
        return prestamoRepository.findById(id);
    }

    @Override
    public List<Prestamo> findPrestamosActivos() {
        // CORREGIDO: Usar Enum en lugar de String
        return prestamoRepository.findByEstado(Prestamo.EstadoPrestamo.ACTIVO);
    }

    @Override
    public List<Prestamo> findPrestamosVencidos() {
        return prestamoRepository.findPrestamosVencidos();
    }

    @Override
    public List<Prestamo> findByUsuarioId(Long usuarioId) {
        return prestamoRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public Prestamo crearPrestamo(Prestamo prestamo) {
        // Validar que el libro está disponible
        Libro libro = prestamo.getLibro();
        if (!libroService.isLibroDisponible(libro.getId())) {
            throw new RuntimeException("El libro no está disponible para préstamo");
        }

        // Validar que el usuario puede realizar préstamos
        Usuario usuario = prestamo.getUsuario();
        if (!puedeRealizarPrestamo(usuario)) {
            throw new RuntimeException("El usuario ha alcanzado el límite máximo de préstamos activos");
        }

        // Configurar fechas y estado
        prestamo.setFechaPrestamo(LocalDateTime.now());
        prestamo.setFechaDevolucionPrevista(LocalDateTime.now().plusDays(DIAS_PRESTAMO));
        prestamo.setEstado(Prestamo.EstadoPrestamo.ACTIVO);
        prestamo.setFechaCreacion(LocalDateTime.now());

        // Guardar préstamo
        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);

        // Actualizar disponibilidad del libro
        libroService.actualizarDisponibilidad(libro.getId(), -1);

        return prestamoGuardado;
    }

    @Override
    public Prestamo devolverPrestamo(Long prestamoId) {
        Optional<Prestamo> prestamoOpt = prestamoRepository.findById(prestamoId);
        if (prestamoOpt.isEmpty()) {
            throw new RuntimeException("Préstamo no encontrado");
        }

        Prestamo prestamo = prestamoOpt.get();

        // Verificar que el préstamo está activo
        if (prestamo.getEstado() != Prestamo.EstadoPrestamo.ACTIVO) {
            throw new RuntimeException("El préstamo ya fue devuelto");
        }

        // Actualizar estado y fecha de devolución
        prestamo.setEstado(Prestamo.EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucionReal(LocalDateTime.now());
        prestamo.setFechaActualizacion(LocalDateTime.now());

        // Calcular multa si hay retraso
        if (prestamo.getFechaDevolucionReal().isAfter(prestamo.getFechaDevolucionPrevista())) {
            long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(
                prestamo.getFechaDevolucionPrevista(), prestamo.getFechaDevolucionReal());
            double multa = diasRetraso * 0.50; // S/ 0.50 por día
            prestamo.setMulta(multa);
        }

        // Guardar cambios
        Prestamo prestamoActualizado = prestamoRepository.save(prestamo);

        // Devolver libro al inventario
        libroService.actualizarDisponibilidad(prestamo.getLibro().getId(), 1);

        return prestamoActualizado;
    }

    @Override
    public Prestamo renovarPrestamo(Long prestamoId, int dias) {
        Optional<Prestamo> prestamoOpt = prestamoRepository.findById(prestamoId);
        if (prestamoOpt.isEmpty()) {
            throw new RuntimeException("Préstamo no encontrado");
        }

        Prestamo prestamo = prestamoOpt.get();

        // Verificar que el préstamo está activo
        if (prestamo.getEstado() != Prestamo.EstadoPrestamo.ACTIVO) {
            throw new RuntimeException("Solo se pueden renovar préstamos activos");
        }

        // Verificar que no tenga multas pendientes
        if (prestamo.getMulta() != null && prestamo.getMulta() > 0) {
            throw new RuntimeException("No se puede renovar un préstamo con multa pendiente");
        }

        // Renovar préstamo
        prestamo.setFechaDevolucionPrevista(prestamo.getFechaDevolucionPrevista().plusDays(dias));
        prestamo.setFechaActualizacion(LocalDateTime.now());

        return prestamoRepository.save(prestamo);
    }

    @Override
    public boolean puedeRealizarPrestamo(Usuario usuario) {
        long prestamosActivos = prestamoRepository.countPrestamosActivosByUsuario(usuario.getId());
        return prestamosActivos < MAX_PRESTAMOS_ACTIVOS;
    }

    @Override
    public long contarPrestamosActivos() {
        // CORREGIDO: Usar Enum en lugar de String
        return prestamoRepository.countByEstado(Prestamo.EstadoPrestamo.ACTIVO);
    }

    @Override
    public long contarPrestamosVencidos() {
        return prestamoRepository.countPrestamosVencidos();
    }

    @Override
    public double calcularTotalMultasPendientes() {
        List<Prestamo> prestamosConMulta = prestamoRepository.findByMultaGreaterThan(0.0);
        return prestamosConMulta.stream()
                .mapToDouble(prestamo -> prestamo.getMulta() != null ? prestamo.getMulta() : 0.0)
                .sum();
    }

    // NUEVOS MÉTODOS IMPLEMENTADOS (VERSIÓN SIMPLIFICADA):
    @Override
    public List<Prestamo> findPrestamosActivosByUsuario(Usuario usuario) {
        // Usar el método del repository que ya existe
        return prestamoRepository.findPrestamosActivosByUsuarioId(usuario.getId());
    }

    @Override
    public List<Prestamo> findHistorialByUsuario(Usuario usuario) {
        // Usar el método del repository que ya existe
        return prestamoRepository.findHistorialByUsuarioId(usuario.getId());
    }

    @Override
    public double calcularMultasPendientesByUsuario(Usuario usuario) {
        // Usar el método del repository
        List<Prestamo> prestamosConMulta = prestamoRepository.findByUsuarioAndMultaGreaterThan(usuario, 0.0);
        return prestamosConMulta.stream()
                .mapToDouble(prestamo -> prestamo.getMulta() != null ? prestamo.getMulta() : 0.0)
                .sum();
    }
}
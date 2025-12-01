package com.biblioteca.akuntachota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "prestamos")
public class Prestamo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "El libro es obligatorio")
    @ManyToOne
    @JoinColumn(name = "libro_id", nullable = false)
    private Libro libro;
    
    @NotNull(message = "El usuario es obligatorio")
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    
    @Column(name = "fecha_prestamo", nullable = false)
    private LocalDateTime fechaPrestamo;
    
    @Column(name = "fecha_devolucion_prevista", nullable = false)
    private LocalDateTime fechaDevolucionPrevista;
    
    @Column(name = "fecha_devolucion_real")
    private LocalDateTime fechaDevolucionReal;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPrestamo estado = EstadoPrestamo.ACTIVO;
    
    private String observaciones;
    
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    // NUEVO CAMPO: Multa
    private Double multa;
    
    // Enumeración para estados del préstamo
    public enum EstadoPrestamo {
        ACTIVO, DEVUELTO, VENCIDO, CANCELADO
    }
    
    // Constructores
    public Prestamo() {
        this.fechaPrestamo = LocalDateTime.now();
        this.fechaDevolucionPrevista = LocalDateTime.now().plusDays(15); // 15 días por defecto
        this.estado = EstadoPrestamo.ACTIVO;
    }
    
    public Prestamo(Libro libro, Usuario usuario) {
        this();
        this.libro = libro;
        this.usuario = usuario;
    }
    
    public Prestamo(Libro libro, Usuario usuario, int diasPrestamo) {
        this();
        this.libro = libro;
        this.usuario = usuario;
        this.fechaDevolucionPrevista = LocalDateTime.now().plusDays(diasPrestamo);
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Libro getLibro() { return libro; }
    public void setLibro(Libro libro) { 
        this.libro = libro; 
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { 
        this.usuario = usuario; 
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public LocalDateTime getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDateTime fechaPrestamo) { 
        this.fechaPrestamo = fechaPrestamo; 
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public LocalDateTime getFechaDevolucionPrevista() { return fechaDevolucionPrevista; }
    public void setFechaDevolucionPrevista(LocalDateTime fechaDevolucionPrevista) { 
        this.fechaDevolucionPrevista = fechaDevolucionPrevista; 
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public LocalDateTime getFechaDevolucionReal() { return fechaDevolucionReal; }
    public void setFechaDevolucionReal(LocalDateTime fechaDevolucionReal) { 
        this.fechaDevolucionReal = fechaDevolucionReal; 
        this.fechaActualizacion = LocalDateTime.now();
        if (fechaDevolucionReal != null) {
            this.estado = EstadoPrestamo.DEVUELTO;
        }
    }
    
    public EstadoPrestamo getEstado() { return estado; }
    public void setEstado(EstadoPrestamo estado) { 
        this.estado = estado; 
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    
    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
    
    // NUEVOS GETTERS Y SETTERS PARA MULTA
    public Double getMulta() { 
        return multa != null ? multa : 0.0; 
    }
    
    public void setMulta(Double multa) { 
        this.multa = multa; 
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    // Método para inicializar fechas antes de persistir
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
    
    // Métodos útiles
    public boolean estaVencido() {
        return estado == EstadoPrestamo.ACTIVO && 
               LocalDateTime.now().isAfter(fechaDevolucionPrevista);
    }
    
    public boolean estaActivo() {
        return estado == EstadoPrestamo.ACTIVO;
    }
    
    public boolean estaDevuelto() {
        return estado == EstadoPrestamo.DEVUELTO;
    }
    
    public void marcarComoDevuelto() {
        this.fechaDevolucionReal = LocalDateTime.now();
        this.estado = EstadoPrestamo.DEVUELTO;
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return "Prestamo{" + "id=" + id + ", libro=" + (libro != null ? libro.getTitulo() : "null") + 
               ", usuario=" + (usuario != null ? usuario.getNombreCompleto() : "null") + 
               ", estado=" + estado + ", multa=" + multa + '}';
    }
}
package com.biblioteca.akuntachota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "libros")
public class Libro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El título es obligatorio")
    @Column(nullable = false)
    private String titulo;
    
    @NotBlank(message = "El autor es obligatorio")
    @Column(nullable = false)
    private String autor;
    
    private String isbn;
    
    private String editorial;
    
    private Integer anioPublicacion;
    
    private String genero;
    
    @Column(length = 1000)
    private String descripcion;
    
    @NotNull(message = "Los ejemplares disponibles son obligatorios")
    @Column(name = "ejemplares_disponibles", nullable = false)
    private Integer ejemplaresDisponibles = 0;
    
    @Column(name = "ejemplares_prestados")
    private Integer ejemplaresPrestados = 0;
    
    @Column(name = "total_ejemplares")
    private Integer totalEjemplares = 0;
    
    private Double precio;
    
    @Column(name = "imagen_url")
    private String imagenUrl;
    
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    // Constructores
    public Libro() {}
    
    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplaresDisponibles = 1;
        this.totalEjemplares = 1;
        this.ejemplaresPrestados = 0;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    
    public Integer getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(Integer anioPublicacion) { this.anioPublicacion = anioPublicacion; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public Integer getEjemplaresDisponibles() { return ejemplaresDisponibles; }
    public void setEjemplaresDisponibles(Integer ejemplaresDisponibles) { 
        this.ejemplaresDisponibles = ejemplaresDisponibles; 
    }
    
    public Integer getEjemplaresPrestados() { return ejemplaresPrestados; }
    public void setEjemplaresPrestados(Integer ejemplaresPrestados) { 
        this.ejemplaresPrestados = ejemplaresPrestados; 
    }
    
    public Integer getTotalEjemplares() { return totalEjemplares; }
    public void setTotalEjemplares(Integer totalEjemplares) { 
        this.totalEjemplares = totalEjemplares; 
    }
    
    
    public void setEjemplaresTotales(Integer totalEjemplares) { 
        this.totalEjemplares = totalEjemplares; 
    }
    
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    
    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
    
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    
    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
    

    public boolean estaDisponible() {
        return ejemplaresDisponibles > 0;
    }
    
    public void prestarEjemplar() {
        if (ejemplaresDisponibles > 0) {
            ejemplaresDisponibles--;
            ejemplaresPrestados++;
        }
    }
    
    public void devolverEjemplar() {
        if (ejemplaresPrestados > 0) {
            ejemplaresDisponibles++;
            ejemplaresPrestados--;
        }
    }
    
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return "Libro{" + "id=" + id + ", titulo=" + titulo + ", autor=" + autor + 
               ", disponibles=" + ejemplaresDisponibles + ", prestados=" + ejemplaresPrestados + '}';
    }
}
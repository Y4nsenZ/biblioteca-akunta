package com.biblioteca.akuntachota.service;

import com.biblioteca.akuntachota.model.Libro;
import java.util.List;
import java.util.Optional;

public interface LibroService {
    
    List<Libro> findAll();
    
    Optional<Libro> findById(Long id);
    
    Libro save(Libro libro);
    
    void deleteById(Long id);
    
    List<Libro> findByTitulo(String titulo);
    
    // MÉTODO CORREGIDO: findByTituloContaining
    List<Libro> findByTituloContaining(String titulo);
    
    List<Libro> findByAutor(String autor);
    
    List<Libro> findByGenero(String genero);
    
    List<Libro> findByGeneroContaining(String genero);
    
    List<Libro> findLibrosDisponibles();
    
    Optional<Libro> findByIsbn(String isbn);
    
    boolean isLibroDisponible(Long libroId);
    
    void actualizarDisponibilidad(Long libroId, int cantidad);
    
    // MÉTODO CORREGIDO: countTotalLibros
    long countTotalLibros();
    
    long countLibrosDisponibles();
    
    List<Libro> findLibrosMasPrestados();
    
    List<Libro> findLibrosAgotados();
}
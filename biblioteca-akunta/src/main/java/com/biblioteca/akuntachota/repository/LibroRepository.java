package com.biblioteca.akuntachota.repository;

import com.biblioteca.akuntachota.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    
    List<Libro> findByAutorContainingIgnoreCase(String autor);
    
    List<Libro> findByGenero(String genero);
    
    List<Libro> findByGeneroContainingIgnoreCase(String genero);
    
    List<Libro> findByEjemplaresDisponiblesGreaterThan(Integer cantidad);
    
    Optional<Libro> findByIsbn(String isbn);
    
    long countByEjemplaresDisponiblesGreaterThan(Integer cantidad);
    
    @Query("SELECT l FROM Libro l WHERE l.ejemplaresDisponibles > 0 ORDER BY l.ejemplaresPrestados DESC")
    List<Libro> findLibrosMasPrestados();
    
    @Query("SELECT l FROM Libro l WHERE l.ejemplaresDisponibles > 0 ORDER BY l.ejemplaresPrestados DESC LIMIT 10")
    List<Libro> findTop10LibrosMasPrestados();
    
    @Query("SELECT COUNT(l) FROM Libro l WHERE l.ejemplaresDisponibles > 0")
    long countLibrosDisponibles();
    
    @Query("SELECT l FROM Libro l WHERE l.ejemplaresDisponibles = 0")
    List<Libro> findLibrosAgotados();
}
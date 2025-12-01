package com.biblioteca.akuntachota.service.impl;

import com.biblioteca.akuntachota.model.Libro;
import com.biblioteca.akuntachota.repository.LibroRepository;
import com.biblioteca.akuntachota.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    @Override
    public Optional<Libro> findById(Long id) {
        return libroRepository.findById(id);
    }

    @Override
    public Libro save(Libro libro) {
        return libroRepository.save(libro);
    }

    @Override
    public void deleteById(Long id) {
        libroRepository.deleteById(id);
    }

    @Override
    public List<Libro> findByTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    // MÉTODO CORREGIDO: findByTituloContaining
    @Override
    public List<Libro> findByTituloContaining(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    public List<Libro> findByAutor(String autor) {
        return libroRepository.findByAutorContainingIgnoreCase(autor);
    }

    @Override
    public List<Libro> findByGenero(String genero) {
        return libroRepository.findByGenero(genero);
    }

    @Override
    public List<Libro> findByGeneroContaining(String genero) {
        return libroRepository.findByGeneroContainingIgnoreCase(genero);
    }

    @Override
    public List<Libro> findLibrosDisponibles() {
        return libroRepository.findByEjemplaresDisponiblesGreaterThan(0);
    }

    @Override
    public Optional<Libro> findByIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn);
    }

    @Override
    public boolean isLibroDisponible(Long libroId) {
        Optional<Libro> libro = libroRepository.findById(libroId);
        return libro.isPresent() && libro.get().getEjemplaresDisponibles() > 0;
    }

    @Override
    public void actualizarDisponibilidad(Long libroId, int cantidad) {
        Optional<Libro> libroOpt = libroRepository.findById(libroId);
        if (libroOpt.isPresent()) {
            Libro libro = libroOpt.get();
            int nuevosDisponibles = libro.getEjemplaresDisponibles() + cantidad;
            if (nuevosDisponibles >= 0) {
                libro.setEjemplaresDisponibles(nuevosDisponibles);
                libroRepository.save(libro);
            }
        }
    }

    // MÉTODO CORREGIDO: countTotalLibros
    @Override
    public long countTotalLibros() {
        return libroRepository.count();
    }

    @Override
    public long countLibrosDisponibles() {
        return libroRepository.countByEjemplaresDisponiblesGreaterThan(0);
    }

    @Override
    public List<Libro> findLibrosMasPrestados() {
        return libroRepository.findLibrosMasPrestados();
    }

    @Override
    public List<Libro> findLibrosAgotados() {
        return libroRepository.findLibrosAgotados();
    }
}
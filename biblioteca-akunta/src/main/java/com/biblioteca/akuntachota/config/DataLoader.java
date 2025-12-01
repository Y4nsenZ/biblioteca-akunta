package com.biblioteca.akuntachota.config;

import com.biblioteca.akuntachota.model.Libro;
import com.biblioteca.akuntachota.model.Usuario;
import com.biblioteca.akuntachota.repository.LibroRepository;
import com.biblioteca.akuntachota.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Cargar datos solo si no existen
        if (libroRepository.count() == 0) {
            cargarLibros();
        }
        
        if (usuarioRepository.count() == 0) {
            cargarUsuarios();
        }
    }

    private void cargarLibros() {
        Libro libro1 = new Libro();
        libro1.setTitulo("Cien años de soledad");
        libro1.setAutor("Gabriel García Márquez");
        libro1.setIsbn("978-8437604947");
        libro1.setEditorial("Cátedra");
        libro1.setAnioPublicacion(1967);
        libro1.setGenero("Realismo mágico");
        libro1.setDescripcion("Una obra maestra de la literatura latinoamericana que narra la historia de la familia Buendía en el pueblo ficticio de Macondo.");
        libro1.setEjemplaresDisponibles(5);
        libro1.setEjemplaresPrestados(2);
        libro1.setTotalEjemplares(7);
        libro1.setPrecio(25.90);
        libro1.setImagenUrl("/images/cien-anos-soledad.jpg");
        libro1.setFechaCreacion(LocalDateTime.now());

        Libro libro2 = new Libro();
        libro2.setTitulo("1984");
        libro2.setAutor("George Orwell");
        libro2.setIsbn("978-8499890944");
        libro2.setEditorial("Debolsillo");
        libro2.setAnioPublicacion(1949);
        libro2.setGenero("Ciencia ficción");
        libro2.setDescripcion("Una distopía que presenta un estado totalitario y el control absoluto sobre los individuos.");
        libro2.setEjemplaresDisponibles(3);
        libro2.setEjemplaresPrestados(1);
        libro2.setTotalEjemplares(4);
        libro2.setPrecio(18.50);
        libro2.setImagenUrl("/images/1984.jpg");
        libro2.setFechaCreacion(LocalDateTime.now());

        Libro libro3 = new Libro();
        libro3.setTitulo("El principito");
        libro3.setAutor("Antoine de Saint-Exupéry");
        libro3.setIsbn("978-8478887197");
        libro3.setEditorial("Salamandra");
        libro3.setAnioPublicacion(1943);
        libro3.setGenero("Fábula");
        libro3.setDescripcion("Un cuento poético que trata temas profundos como el amor, la amistad y la pérdida.");
        libro3.setEjemplaresDisponibles(8);
        libro3.setEjemplaresPrestados(0);
        libro3.setTotalEjemplares(8);
        libro3.setPrecio(15.75);
        libro3.setImagenUrl("/images/principito.jpg");
        libro3.setFechaCreacion(LocalDateTime.now());

        Libro libro4 = new Libro();
        libro4.setTitulo("Don Quijote de la Mancha");
        libro4.setAutor("Miguel de Cervantes");
        libro4.setIsbn("978-8467031250");
        libro4.setEditorial("Real Academia Española");
        libro4.setAnioPublicacion(1605);
        libro4.setGenero("Novela");
        libro4.setDescripcion("Considerada la primera novela moderna y una de las mejores obras de la literatura universal.");
        libro4.setEjemplaresDisponibles(6);
        libro4.setEjemplaresPrestados(3);
        libro4.setTotalEjemplares(9);
        libro4.setPrecio(32.00);
        libro4.setImagenUrl("/images/quijote.jpg");
        libro4.setFechaCreacion(LocalDateTime.now());

        libroRepository.saveAll(Arrays.asList(libro1, libro2, libro3, libro4));
    }

    private void cargarUsuarios() {
        Usuario admin = new Usuario();
        admin.setNombre("Administrador");
        admin.setApellido("Sistema");
        admin.setEmail("admin@biblioteca.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        // CORREGIDO: Usar Usuario.Rol.ADMIN
        admin.setRol(Usuario.Rol.ADMIN);
        // CORREGIDO: Usar setActivo en lugar de setActive
        admin.setActivo(true);
        admin.setFechaCreacion(LocalDateTime.now());

        Usuario usuario1 = new Usuario();
        usuario1.setNombre("Juan");
        usuario1.setApellido("Pérez");
        usuario1.setEmail("juan@email.com");
        usuario1.setPassword(passwordEncoder.encode("usuario123"));
        // CORREGIDO: Usar Usuario.Rol.USUARIO
        usuario1.setRol(Usuario.Rol.USUARIO);
        // CORREGIDO: Usar setActivo en lugar de setActive
        usuario1.setActivo(true);
        usuario1.setFechaCreacion(LocalDateTime.now());

        Usuario usuario2 = new Usuario();
        usuario2.setNombre("María");
        usuario2.setApellido("García");
        usuario2.setEmail("maria@email.com");
        usuario2.setPassword(passwordEncoder.encode("usuario123"));
        // CORREGIDO: Usar Usuario.Rol.USUARIO
        usuario2.setRol(Usuario.Rol.USUARIO);
        // CORREGIDO: Usar setActivo en lugar de setActive
        usuario2.setActivo(true);
        usuario2.setFechaCreacion(LocalDateTime.now());

        usuarioRepository.saveAll(Arrays.asList(admin, usuario1, usuario2));
    }
}
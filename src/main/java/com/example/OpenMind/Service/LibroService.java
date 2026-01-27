package com.example.OpenMind.Service;

import com.example.OpenMind.Entity.Libro;
import com.example.OpenMind.Repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    // Crear libro
    public Libro crearLibro(Libro libro) {
        libro.setDescargasTotales(0);
        libro.setVistasTotales(0);
        return libroRepository.save(libro);
    }

    // Listar todos
    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    // Buscar por ID
    public Libro obtenerLibroPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    // Actualizar
    public Libro actualizarLibro(Long id, Libro libro) {
        Libro existente = obtenerLibroPorId(id);

        existente.setTitulo(libro.getTitulo());
        existente.setDescripcion(libro.getDescripcion());
        existente.setPaginas(libro.getPaginas());
        existente.setPortada(libro.getPortada());
        existente.setArchivoPdf(libro.getArchivoPdf());

        return libroRepository.save(existente);
    }

    // Eliminar
    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }
}

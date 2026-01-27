package com.example.OpenMind.Service;

import com.example.OpenMind.Entity.Ejemplar;
import com.example.OpenMind.Repository.EjemplarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EjemplarService {
    private final EjemplarRepository ejemplarRepository;

    public EjemplarService(EjemplarRepository ejemplarRepository) {
        this.ejemplarRepository = ejemplarRepository;
    }

    // Crear ejemplar
    public Ejemplar crearEjemplar(Ejemplar ejemplar) {
        return ejemplarRepository.save(ejemplar);
    }

    // Listar todos
    public List<Ejemplar> listarEjemplares() {
        return ejemplarRepository.findAll();
    }

    // Buscar por ID
    public Ejemplar obtenerEjemplarPorId(Long id) {
        return ejemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));
    }

    // Actualizar
    public Ejemplar actualizarEjemplar(Long id, Ejemplar ejemplar) {
        Ejemplar existente = obtenerEjemplarPorId(id);
        return ejemplarRepository.save(existente);
    }

    // Eliminar
    public void eliminarEjemplar(Long id) {
        ejemplarRepository.deleteById(id);
    }
}

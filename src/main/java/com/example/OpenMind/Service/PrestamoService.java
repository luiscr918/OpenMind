package com.example.OpenMind.Service;

import com.example.OpenMind.Entity.Prestamo;
import com.example.OpenMind.Enums.EstadoPrestamo;
import com.example.OpenMind.Repository.PrestamoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;

    public PrestamoService(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    // Crear préstamo
    public Prestamo crearPrestamo(Prestamo prestamo) {
        prestamo.setFechaSalida(LocalDate.now());
        prestamo.setEstadoPrestamo(EstadoPrestamo.ACTIVO);
        return prestamoRepository.save(prestamo);
    }

    // Listar todos
    public List<Prestamo> listarPrestamos() {
        return prestamoRepository.findAll();
    }

    // Buscar por id
    public Prestamo obtenerPrestamoPorId(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));
    }

    // Devolucion
    public Prestamo devolverPrestamo(Long id) {
        Prestamo prestamo = obtenerPrestamoPorId(id);
        prestamo.setEstadoPrestamo(EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now());
        return prestamoRepository.save(prestamo);
    }

    // Eliminar
    public void eliminarPrestamo(Long id) {
        prestamoRepository.deleteById(id);
    }
}

package com.example.OpenMind.Controller;

import com.example.OpenMind.Entity.Prestamo;
import com.example.OpenMind.Service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping
    public Prestamo crearPrestamo(@Valid @RequestBody Prestamo prestamo) {
        return prestamoService.crearPrestamo(prestamo);
    }

    @GetMapping
    public List<Prestamo> listarPrestamos() {
        return prestamoService.listarPrestamos();
    }

    @GetMapping("/{id}")
    public Prestamo obtenerPrestamo(@PathVariable Long id) {
        return prestamoService.obtenerPrestamoPorId(id);
    }

    @PutMapping("/{id}/devolver")
    public Prestamo devolverPrestamo(@PathVariable Long id) {
        return prestamoService.devolverPrestamo(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarPrestamo(@PathVariable Long id) {
        prestamoService.eliminarPrestamo(id);
    }
}

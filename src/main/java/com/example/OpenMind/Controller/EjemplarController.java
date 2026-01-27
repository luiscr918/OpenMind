package com.example.OpenMind.Controller;

import com.example.OpenMind.Entity.Ejemplar;
import com.example.OpenMind.Service.EjemplarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ejemplares")
public class EjemplarController {
    private final EjemplarService ejemplarService;

    public EjemplarController(EjemplarService ejemplarService) {
        this.ejemplarService = ejemplarService;
    }

    @PostMapping
    public Ejemplar crearEjemplar(@Valid @RequestBody Ejemplar ejemplar) {
        return ejemplarService.crearEjemplar(ejemplar);
    }

    @GetMapping
    public List<Ejemplar> listarEjemplares() {
        return ejemplarService.listarEjemplares();
    }

    @GetMapping("/{id}")
    public Ejemplar obtenerEjemplar(@PathVariable Long id) {
        return ejemplarService.obtenerEjemplarPorId(id);
    }

    @PutMapping("/{id}")
    public Ejemplar actualizarEjemplar(@PathVariable Long id,
                                       @Valid @RequestBody Ejemplar ejemplar) {
        return ejemplarService.actualizarEjemplar(id, ejemplar);
    }

    @DeleteMapping("/{id}")
    public void eliminarEjemplar(@PathVariable Long id) {
        ejemplarService.eliminarEjemplar(id);
    }
}

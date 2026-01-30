package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Presidente;
import org.example.service.PresidenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(PresidenteController.MAPPING)
public class PresidenteController {

    public static final String MAPPING = "/presidente";

    @Autowired
    private PresidenteService presidenteService;

    @Operation(summary = "Crear un nuevo presidente")
    @PostMapping
    public Presidente crearPresidente(@RequestBody Presidente presidente) {
        return presidenteService.savePresidente(presidente);
    }

    @Operation(summary = "Obtener todos los presidentes")
    @GetMapping
    public List<Presidente> obtenerPresidentes() {
        return presidenteService.getAllPresidentes();
    }

    @Operation(summary = "Obtener presidente por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Presidente> obtenerPresidentePorId(@PathVariable String id) {
        return presidenteService.getPresidenteById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un presidente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPresidente(
            @PathVariable String id,
            @RequestBody Presidente presidente
    ) {
        try {
            return ResponseEntity.ok(presidenteService.updatePresidente(id, presidente));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(summary = "Eliminar un presidente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPresidente(@PathVariable String id) {
        if (presidenteService.deletePresidenteById(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

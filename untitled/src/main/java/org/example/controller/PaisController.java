package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Pais;
import org.example.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(PaisController.MAPPING)
public class PaisController {

    public static final String MAPPING = "/pais";

    @Autowired
    private PaisService paisService;

    @Operation(summary = "Crear un nuevo país")
    @PostMapping
    public ResponseEntity<?> crearPais(@RequestBody Pais pais) {
        try {
            return ResponseEntity.ok(paisService.savePais(pais));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(summary = "Obtener todos los países")
    @GetMapping
    public List<Pais> obtenerPaises() {
        return paisService.getAllPaises();
    }

    @Operation(summary = "Obtener país por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Pais> obtenerPaisPorId(@PathVariable String id) {
        return paisService.getPaisById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un país")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPais(
            @PathVariable String id,
            @RequestBody Pais pais
    ) {
        try {
            return ResponseEntity.ok(paisService.updatePais(id, pais));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(summary = "Eliminar un país")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPais(@PathVariable String id) {
        if (paisService.deletePaisById(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

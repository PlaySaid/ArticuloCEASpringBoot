package com.udec.Articulo.entrypoint.rest.v1.controller;

import com.udec.Articulo.adapter.databases.sql.dto.ArticuloDTO;
import com.udec.Articulo.core.port.in.ArticuloUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/articulos")
public class ArticuloController {

    private final ArticuloUseCase service;

    public ArticuloController(ArticuloUseCase service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ArticuloDTO dto) {
        return ResponseEntity.ok(service.crear(dto.toDomain()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody ArticuloDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto.toDomain()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

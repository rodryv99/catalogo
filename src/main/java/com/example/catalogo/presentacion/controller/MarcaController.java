package com.example.catalogo.presentacion.controller;

import com.example.catalogo.negocio.dto.MarcaDTO;
import com.example.catalogo.negocio.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {
    
    @Autowired
    private MarcaService marcaService;
    
    @GetMapping
    public ResponseEntity<List<MarcaDTO>> listarTodas() {
        return ResponseEntity.ok(marcaService.listarTodas());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MarcaDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(marcaService.obtenerPorId(id));
    }
    
    @PostMapping
    public ResponseEntity<MarcaDTO> crear(@RequestBody MarcaDTO marcaDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marcaService.crear(marcaDTO));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MarcaDTO> actualizar(@PathVariable Long id, @RequestBody MarcaDTO marcaDTO) {
        return ResponseEntity.ok(marcaService.actualizar(id, marcaDTO));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        marcaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
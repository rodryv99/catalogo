package com.example.catalogo.negocio.service;

import com.example.catalogo.datos.entity.Marca;
import com.example.catalogo.datos.repository.MarcaRepository;
import com.example.catalogo.negocio.dto.MarcaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarcaService {
    
    @Autowired
    private MarcaRepository marcaRepository;
    
    public List<MarcaDTO> listarTodas() {
        return marcaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }
    
    public MarcaDTO obtenerPorId(Long id) {
        Marca marca = marcaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        return convertirADTO(marca);
    }
    
    public MarcaDTO crear(MarcaDTO dto) {
        Marca marca = new Marca();
        marca.setNombre(dto.getNombre());
        marca.setDescripcion(dto.getDescripcion());
        return convertirADTO(marcaRepository.save(marca));
    }
    
    public MarcaDTO actualizar(Long id, MarcaDTO dto) {
        Marca marca = marcaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        marca.setNombre(dto.getNombre());
        marca.setDescripcion(dto.getDescripcion());
        return convertirADTO(marcaRepository.save(marca));
    }
    
    public void eliminar(Long id) {
        marcaRepository.deleteById(id);
    }
    
    private MarcaDTO convertirADTO(Marca marca) {
        return new MarcaDTO(marca.getId(), marca.getNombre(), marca.getDescripcion());
    }
}
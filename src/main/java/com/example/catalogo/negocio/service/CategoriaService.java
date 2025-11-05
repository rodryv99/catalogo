package com.example.catalogo.negocio.service;

import com.example.catalogo.datos.entity.Categoria;
import com.example.catalogo.datos.repository.CategoriaRepository;
import com.example.catalogo.negocio.dto.CategoriaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    public List<CategoriaDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }
    
    public CategoriaDTO obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        return convertirADTO(categoria);
    }
    
    public CategoriaDTO crear(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());
        if (dto.getCategoriaPadreId() != null) {
            Categoria padre = categoriaRepository.findById(dto.getCategoriaPadreId())
                .orElseThrow(() -> new RuntimeException("Categoría padre no encontrada"));
            categoria.setCategoriaPadre(padre);
        }
        return convertirADTO(categoriaRepository.save(categoria));
    }
    
    public CategoriaDTO actualizar(Long id, CategoriaDTO dto) {
        Categoria categoria = categoriaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());
        if (dto.getCategoriaPadreId() != null) {
            Categoria padre = categoriaRepository.findById(dto.getCategoriaPadreId())
                .orElseThrow(() -> new RuntimeException("Categoría padre no encontrada"));
            categoria.setCategoriaPadre(padre);
        }
        return convertirADTO(categoriaRepository.save(categoria));
    }
    
    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
    
    private CategoriaDTO convertirADTO(Categoria categoria) {
        Long padreId = categoria.getCategoriaPadre() != null ? categoria.getCategoriaPadre().getId() : null;
        return new CategoriaDTO(categoria.getId(), categoria.getNombre(), 
            categoria.getDescripcion(), padreId);
    }
}
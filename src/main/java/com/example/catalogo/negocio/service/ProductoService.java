package com.example.catalogo.negocio.service;

import com.example.catalogo.datos.entity.Categoria;
import com.example.catalogo.datos.entity.Marca;
import com.example.catalogo.datos.entity.Producto;
import com.example.catalogo.datos.repository.CategoriaRepository;
import com.example.catalogo.datos.repository.MarcaRepository;
import com.example.catalogo.datos.repository.ProductoRepository;
import com.example.catalogo.negocio.dto.ProductoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private MarcaRepository marcaRepository;
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }
    
    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        return convertirADTO(producto);
    }
    
    public ProductoDTO crear(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setImagenUrl(dto.getImagenUrl());
        
        Marca marca = marcaRepository.findById(dto.getMarcaId())
            .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        producto.setMarca(marca);
        
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        producto.setCategoria(categoria);
        
        return convertirADTO(productoRepository.save(producto));
    }
    
    public ProductoDTO actualizar(Long id, ProductoDTO dto) {
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setImagenUrl(dto.getImagenUrl());
        
        Marca marca = marcaRepository.findById(dto.getMarcaId())
            .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        producto.setMarca(marca);
        
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        producto.setCategoria(categoria);
        
        return convertirADTO(productoRepository.save(producto));
    }
    
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
    
    private ProductoDTO convertirADTO(Producto producto) {
        return new ProductoDTO(producto.getId(), producto.getNombre(), 
            producto.getDescripcion(), producto.getPrecio(), producto.getImagenUrl(),
            producto.getMarca().getId(), producto.getCategoria().getId());
    }
}
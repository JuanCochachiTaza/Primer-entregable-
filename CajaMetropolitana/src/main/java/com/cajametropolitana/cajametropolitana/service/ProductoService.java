package com.cajametropolitana.cajametropolitana.service;

import com.cajametropolitana.cajametropolitana.model.Producto;
import com.cajametropolitana.cajametropolitana.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
}

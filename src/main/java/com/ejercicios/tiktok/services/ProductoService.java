package com.ejercicios.tiktok.services;

import com.ejercicios.tiktok.entity.Producto;
import com.ejercicios.tiktok.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public List<Producto> listarPorPrecio() {
        return productoRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Producto::getPrecio,
                        Comparator.nullsLast(Double::compare)))
                .toList();


    }
}
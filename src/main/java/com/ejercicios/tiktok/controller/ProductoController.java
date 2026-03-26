package com.ejercicios.tiktok.controller;

import com.ejercicios.tiktok.entity.Producto;
import com.ejercicios.tiktok.services.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listarProductos() {
       return  productoService.listarTodos();
    }

    @GetMapping("/ordenado-por-precio")
    public List<Producto> listarPorPrecio() {
       return productoService.listarPorPrecio();
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
      return  productoService.guardar(producto);
    }

}

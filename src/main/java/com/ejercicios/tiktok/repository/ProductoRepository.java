package com.ejercicios.tiktok.repository;

import com.ejercicios.tiktok.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}

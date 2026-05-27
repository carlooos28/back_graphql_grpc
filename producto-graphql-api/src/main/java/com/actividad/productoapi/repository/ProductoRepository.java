package com.actividad.productoapi.repository;

import com.actividad.productoapi.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}

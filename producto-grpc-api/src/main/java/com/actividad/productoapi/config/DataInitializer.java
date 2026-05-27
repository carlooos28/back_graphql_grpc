package com.actividad.productoapi.config;

import com.actividad.productoapi.entity.Producto;
import com.actividad.productoapi.repository.ProductoRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataInitializer implements ApplicationRunner {

    private final ProductoRepository productoRepository;

    public DataInitializer(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (productoRepository.count() > 0) {
            return;
        }

        productoRepository.saveAll(List.of(
                crearProducto("Teclado mecanico", "Teclado para programacion y escritura", "180000"),
                crearProducto("Mouse ergonomico", "Mouse inalambrico para oficina", "95000"),
                crearProducto("Monitor 24 pulgadas", "Monitor full HD para trabajo diario", "620000")
        ));
    }

    private Producto crearProducto(String nombre, String descripcion, String precio) {
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(new BigDecimal(precio));
        return producto;
    }
}

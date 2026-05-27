package com.actividad.productoapi.service;

import com.actividad.productoapi.dto.ProductoRequest;
import com.actividad.productoapi.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {

    ProductoResponse crearProducto(ProductoRequest request);

    List<ProductoResponse> listarProductos();

    ProductoResponse obtenerProductoPorId(Long id);

    ProductoResponse actualizarProducto(Long id, ProductoRequest request);

    void eliminarProducto(Long id);
}

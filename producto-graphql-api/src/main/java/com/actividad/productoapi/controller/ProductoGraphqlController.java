package com.actividad.productoapi.controller;

import com.actividad.productoapi.dto.ProductoRequest;
import com.actividad.productoapi.dto.ProductoResponse;
import com.actividad.productoapi.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ProductoGraphqlController {

    private final ProductoService productoService;

    public ProductoGraphqlController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @QueryMapping
    public List<ProductoResponse> productos() {
        return productoService.listarProductos();
    }

    @QueryMapping
    public ProductoResponse productoPorId(@Argument Long id) {
        return productoService.obtenerProductoPorId(id);
    }

    @MutationMapping
    public ProductoResponse crearProducto(@Argument @Valid ProductoRequest input) {
        return productoService.crearProducto(input);
    }

    @MutationMapping
    public ProductoResponse actualizarProducto(@Argument Long id, @Argument @Valid ProductoRequest input) {
        return productoService.actualizarProducto(id, input);
    }

    @MutationMapping
    public Boolean eliminarProducto(@Argument Long id) {
        productoService.eliminarProducto(id);
        return true;
    }
}

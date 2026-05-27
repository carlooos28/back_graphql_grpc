package com.actividad.productoapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Producto devuelto por la API")
public class ProductoResponse {

    @Schema(description = "Identificador unico del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre comercial del producto", example = "Teclado mecanico")
    private String nombre;

    @Schema(description = "Descripcion corta del producto", example = "Teclado mecanico para programacion")
    private String descripcion;

    @Schema(description = "Precio del producto en pesos colombianos", example = "180000.00")
    private BigDecimal precio;

    public ProductoResponse() {
    }

    public ProductoResponse(Long id, String nombre, String descripcion, BigDecimal precio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}

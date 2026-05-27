package com.actividad.productoapi.grpcservice;

import com.actividad.productoapi.dto.ProductoRequest;
import com.actividad.productoapi.dto.ProductoResponse;
import com.actividad.productoapi.exception.ResourceNotFoundException;
import com.actividad.productoapi.grpc.ActualizarProductoRequestGrpc;
import com.actividad.productoapi.grpc.EliminarProductoResponseGrpc;
import com.actividad.productoapi.grpc.EmptyGrpc;
import com.actividad.productoapi.grpc.ProductoGrpcServiceGrpc;
import com.actividad.productoapi.grpc.ProductoIdRequestGrpc;
import com.actividad.productoapi.grpc.ProductoListResponseGrpc;
import com.actividad.productoapi.grpc.ProductoRequestGrpc;
import com.actividad.productoapi.grpc.ProductoResponseGrpc;
import com.actividad.productoapi.service.ProductoService;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductoGrpcEndpoint extends ProductoGrpcServiceGrpc.ProductoGrpcServiceImplBase {

    private final ProductoService productoService;

    public ProductoGrpcEndpoint(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Override
    public void crearProducto(ProductoRequestGrpc request, StreamObserver<ProductoResponseGrpc> responseObserver) {
        execute(responseObserver, () -> toGrpc(productoService.crearProducto(toRequest(request))));
    }

    @Override
    public void listarProductos(EmptyGrpc request, StreamObserver<ProductoListResponseGrpc> responseObserver) {
        execute(responseObserver, () -> {
            ProductoListResponseGrpc.Builder builder = ProductoListResponseGrpc.newBuilder();
            productoService.listarProductos().stream()
                    .map(this::toGrpc)
                    .forEach(builder::addProductos);
            return builder.build();
        });
    }

    @Override
    public void obtenerProducto(ProductoIdRequestGrpc request, StreamObserver<ProductoResponseGrpc> responseObserver) {
        execute(responseObserver, () -> toGrpc(productoService.obtenerProductoPorId(validId(request.getId()))));
    }

    @Override
    public void actualizarProducto(
            ActualizarProductoRequestGrpc request,
            StreamObserver<ProductoResponseGrpc> responseObserver
    ) {
        execute(responseObserver, () -> toGrpc(productoService.actualizarProducto(
                validId(request.getId()),
                toRequest(request.getProducto())
        )));
    }

    @Override
    public void eliminarProducto(
            ProductoIdRequestGrpc request,
            StreamObserver<EliminarProductoResponseGrpc> responseObserver
    ) {
        execute(responseObserver, () -> {
            productoService.eliminarProducto(validId(request.getId()));
            return EliminarProductoResponseGrpc.newBuilder()
                    .setEliminado(true)
                    .setMensaje("Producto eliminado correctamente.")
                    .build();
        });
    }

    private <T> void execute(StreamObserver<T> responseObserver, GrpcAction<T> action) {
        try {
            responseObserver.onNext(action.run());
            responseObserver.onCompleted();
        } catch (IllegalArgumentException exception) {
            responseObserver.onError(Status.INVALID_ARGUMENT
                    .withDescription(exception.getMessage())
                    .asRuntimeException());
        } catch (ResourceNotFoundException exception) {
            responseObserver.onError(Status.NOT_FOUND
                    .withDescription(exception.getMessage())
                    .asRuntimeException());
        } catch (Exception exception) {
            responseObserver.onError(Status.INTERNAL
                    .withDescription("Ocurrio un error interno en el servidor gRPC.")
                    .asRuntimeException());
        }
    }

    private ProductoRequest toRequest(ProductoRequestGrpc request) {
        if (request.getNombre() == null || request.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (request.getNombre().length() > 100) {
            throw new IllegalArgumentException("El nombre no puede superar los 100 caracteres.");
        }
        if (request.getDescripcion() == null || request.getDescripcion().isBlank()) {
            throw new IllegalArgumentException("La descripcion es obligatoria.");
        }
        if (request.getDescripcion().length() > 255) {
            throw new IllegalArgumentException("La descripcion no puede superar los 255 caracteres.");
        }
        if (request.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }

        ProductoRequest productoRequest = new ProductoRequest();
        productoRequest.setNombre(request.getNombre());
        productoRequest.setDescripcion(request.getDescripcion());
        productoRequest.setPrecio(BigDecimal.valueOf(request.getPrecio()));
        return productoRequest;
    }

    private long validId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser mayor que cero.");
        }
        return id;
    }

    private ProductoResponseGrpc toGrpc(ProductoResponse response) {
        return ProductoResponseGrpc.newBuilder()
                .setId(response.getId())
                .setNombre(response.getNombre())
                .setDescripcion(response.getDescripcion())
                .setPrecio(response.getPrecio().doubleValue())
                .build();
    }

    @FunctionalInterface
    private interface GrpcAction<T> {
        T run();
    }
}

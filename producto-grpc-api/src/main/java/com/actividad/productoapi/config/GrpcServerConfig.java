package com.actividad.productoapi.config;

import com.actividad.productoapi.grpcservice.ProductoGrpcEndpoint;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.SmartLifecycle;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
public class GrpcServerConfig implements SmartLifecycle {

    private final int port;
    private final boolean enabled;
    private final ProductoGrpcEndpoint productoGrpcEndpoint;
    private Server server;
    private boolean running;

    public GrpcServerConfig(
            @Value("${grpc.server.port:9090}") int port,
            @Value("${grpc.server.enabled:true}") boolean enabled,
            ProductoGrpcEndpoint productoGrpcEndpoint
    ) {
        this.port = port;
        this.enabled = enabled;
        this.productoGrpcEndpoint = productoGrpcEndpoint;
    }

    @Override
    public void start() {
        if (!enabled) {
            return;
        }

        try {
            server = ServerBuilder.forPort(port)
                    .addService(productoGrpcEndpoint)
                    .build()
                    .start();
            running = true;
        } catch (IOException exception) {
            throw new IllegalStateException("No fue posible iniciar el servidor gRPC en el puerto " + port + ".", exception);
        }
    }

    @Override
    public void stop() {
        if (server != null) {
            server.shutdown();
        }
        running = false;
    }

    @Override
    public boolean isRunning() {
        return running;
    }
}

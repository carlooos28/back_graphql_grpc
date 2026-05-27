# Producto gRPC API

Segunda aplicacion backend de la actividad Unidad 4. Implementa CRUD de `Producto` mediante gRPC sobre PostgreSQL usando Spring Boot, Protocol Buffers y Hibernate/JPA.

Repositorio GitHub de la entrega:

```text
https://github.com/carlooos28/back_graphql_grpc
```

## Objetivo

Construir una aplicacion web backend que permita crear, consultar, actualizar y eliminar productos usando gRPC como mecanismo principal de comunicacion punto a punto.

## Tecnologias

- Java 17
- Spring Boot 3.3.5
- gRPC Java
- Protocol Buffers
- Spring Data JPA
- Hibernate ORM
- PostgreSQL 16
- Maven
- Docker Compose
- Swagger como apoyo para verificar endpoints HTTP auxiliares

## Entidad Producto

La entidad `Producto` se encuentra en `src/main/java/com/actividad/productoapi/entity/Producto.java` y contiene:

- `id`: identificador unico autogenerado.
- `nombre`: nombre del producto.
- `descripcion`: descripcion breve.
- `precio`: valor numerico del producto.

Hibernate/JPA crea y administra la tabla `productos` sin escribir SQL manual para el CRUD.

## Ejecutar

```bash
mvn -DskipTests package
docker-compose up --build
```

Para dejarlo en segundo plano:

```bash
docker-compose up -d --build
```

## Puertos

- gRPC: `localhost:9090`
- Health HTTP de apoyo: http://localhost:8082/api/health
- Swagger de apoyo: http://localhost:8082/swagger-ui/index.html

## Contrato gRPC

El contrato esta en:

```text
src/main/proto/producto.proto
```

Servicio:

```proto
service ProductoGrpcService {
  rpc CrearProducto (ProductoRequestGrpc) returns (ProductoResponseGrpc);
  rpc ListarProductos (EmptyGrpc) returns (ProductoListResponseGrpc);
  rpc ObtenerProducto (ProductoIdRequestGrpc) returns (ProductoResponseGrpc);
  rpc ActualizarProducto (ActualizarProductoRequestGrpc) returns (ProductoResponseGrpc);
  rpc EliminarProducto (ProductoIdRequestGrpc) returns (EliminarProductoResponseGrpc);
}
```

## Probar Con grpcurl

`curl` normal no sirve para gRPC porque gRPC usa HTTP/2 y Protocol Buffers. La alternativa de consola es `grpcurl`.

Crear producto:

```bash
grpcurl -plaintext \
  -import-path src/main/proto \
  -proto producto.proto \
  -d '{"nombre":"Monitor 24 pulgadas","descripcion":"Monitor full HD para trabajo diario","precio":620000}' \
  localhost:9090 producto.ProductoGrpcService/CrearProducto
```

Listar productos:

```bash
grpcurl -plaintext \
  -import-path src/main/proto \
  -proto producto.proto \
  -d '{}' \
  localhost:9090 producto.ProductoGrpcService/ListarProductos
```

Obtener producto:

```bash
grpcurl -plaintext \
  -import-path src/main/proto \
  -proto producto.proto \
  -d '{"id":1}' \
  localhost:9090 producto.ProductoGrpcService/ObtenerProducto
```

Actualizar producto:

```bash
grpcurl -plaintext \
  -import-path src/main/proto \
  -proto producto.proto \
  -d '{"id":1,"producto":{"nombre":"Monitor 27 pulgadas","descripcion":"Monitor QHD para productividad","precio":980000}}' \
  localhost:9090 producto.ProductoGrpcService/ActualizarProducto
```

Eliminar producto:

```bash
grpcurl -plaintext \
  -import-path src/main/proto \
  -proto producto.proto \
  -d '{"id":1}' \
  localhost:9090 producto.ProductoGrpcService/EliminarProducto
```

## Probar Con Postman o Insomnia

1. Crear una solicitud gRPC.
2. Usar servidor `localhost:9090`.
3. Importar `src/main/proto/producto.proto`.
4. Seleccionar `producto.ProductoGrpcService`.
5. Probar `CrearProducto`, `ListarProductos`, `ObtenerProducto`, `ActualizarProducto` y `EliminarProducto`.

## Detener

```bash
docker-compose down
```

## Subir a GitHub

Este proyecto se sube junto con la aplicacion GraphQL desde la carpeta raiz del trabajo:

```bash
cd /Users/carlosmoreno/projects/14_trabajo_maestria
git init
git branch -M main
git add README.md .gitignore producto-graphql-api producto-grpc-api
git commit -m "Entrega backend GraphQL y gRPC"
git remote add origin https://github.com/carlooos28/back_graphql_grpc.git
git push -u origin main
```

Si el remoto `origin` ya existe:

```bash
git remote set-url origin https://github.com/carlooos28/back_graphql_grpc.git
git push -u origin main
```

## Explicacion Para el Video

Guion sugerido:

1. Presentar esta aplicacion como la segunda parte de la entrega: backend gRPC para CRUD de productos.
2. Mostrar `pom.xml` y mencionar Spring Boot, gRPC Java, Protocol Buffers, Spring Data JPA, PostgreSQL y Docker.
3. Mostrar la entidad `Producto` y explicar sus campos: `id`, `nombre`, `descripcion`, `precio`.
4. Mostrar el repositorio JPA y explicar que Hibernate administra la tabla y las operaciones contra la base de datos.
5. Mostrar `src/main/proto/producto.proto` y explicar que ahi esta el contrato gRPC.
6. Explicar que Maven genera clases Java a partir del archivo `.proto`.
7. Mostrar `ProductoGrpcEndpoint` y explicar que implementa los metodos CRUD del contrato gRPC.
8. Levantar el proyecto con `mvn -DskipTests package` y `docker-compose up --build`.
9. Probar con `grpcurl`, Postman o Insomnia: crear, listar, consultar por id, actualizar y eliminar.
10. Mostrar la URL del repositorio: `https://github.com/carlooos28/back_graphql_grpc`.
11. Cerrar indicando que gRPC sirve para comunicacion punto a punto con contratos fuertemente tipados y mensajes eficientes.

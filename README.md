# Actividad Sumativa Unidad 4

Modulo: Arquitectura de Aplicaciones Web.

Este repositorio contiene **dos aplicaciones backend independientes** para CRUD de productos sobre base de datos:

1. `producto-graphql-api`: aplicacion web backend con API GraphQL.
2. `producto-grpc-api`: aplicacion web backend con API gRPC.

Ambas aplicaciones usan Spring Boot, Hibernate/JPA como ORM, PostgreSQL y Docker Compose. Cada proyecto tiene su propio README, Dockerfile, `docker-compose.yml`, base de datos y puertos.

Repositorio GitHub:

```text
https://github.com/carlooos28/back_graphql_grpc
```

## Estructura

```text
producto-graphql-api/
  API GraphQL para CRUD de Producto
  HTTP local: 8081
  PostgreSQL local: 5434

producto-grpc-api/
  API gRPC para CRUD de Producto
  HTTP de apoyo local: 8082
  gRPC local: 9090
  PostgreSQL local: 5435
```

## Ejecutar Todo

Terminal 1:

```bash
cd producto-graphql-api
mvn -DskipTests package
docker-compose up --build
```

Terminal 2:

```bash
cd producto-grpc-api
mvn -DskipTests package
docker-compose up --build
```

## URLs y Puertos

GraphQL:

- GraphiQL: http://localhost:8081/graphiql
- Endpoint GraphQL: http://localhost:8081/graphql
- Swagger de apoyo: http://localhost:8081/swagger-ui/index.html

gRPC:

- Servidor gRPC: `localhost:9090`
- Health HTTP de apoyo: http://localhost:8082/api/health
- Swagger de apoyo: http://localhost:8082/swagger-ui/index.html

## Pruebas Desde Terminal

GraphQL se puede probar con `curl`.

gRPC no se prueba con `curl` normal porque usa HTTP/2 y Protocol Buffers. Para terminal se usa `grpcurl`, que cumple una funcion similar a `curl`, pero para gRPC.

## Subir a GitHub

Desde la carpeta raiz:

```bash
cd /Users/carlosmoreno/projects/14_trabajo_maestria
git init
git branch -M main
git add README.md .gitignore producto-graphql-api producto-grpc-api
git commit -m "Entrega backend GraphQL y gRPC"
git remote add origin https://github.com/carlooos28/back_graphql_grpc.git
git push -u origin main
```

Si `origin` ya existe:

```bash
git remote set-url origin https://github.com/carlooos28/back_graphql_grpc.git
git push -u origin main
```

La carpeta `producto-api` corresponde a una version integrada anterior y queda ignorada por `.gitignore`. La entrega final esta en `producto-graphql-api` y `producto-grpc-api`.

## Guion General Para el Video

1. Presentar el objetivo: dos aplicaciones backend, una GraphQL y otra gRPC.
2. Mostrar la estructura del repositorio y explicar que son proyectos independientes.
3. Mostrar la entidad `Producto` con `id`, `nombre`, `descripcion` y `precio`.
4. Explicar que ambas usan Hibernate/JPA como ORM y PostgreSQL como base de datos.
5. Ejecutar y probar la app GraphQL con GraphiQL o `curl`.
6. Ejecutar y probar la app gRPC con Postman, Insomnia o `grpcurl`.
7. Mostrar Docker Compose y los puertos usados.
8. Mostrar la URL del repositorio en GitHub: `https://github.com/carlooos28/back_graphql_grpc`.

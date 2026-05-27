# Producto GraphQL API

Primera aplicacion backend de la actividad Unidad 4. Implementa CRUD de `Producto` mediante GraphQL sobre PostgreSQL usando Spring Boot y Hibernate/JPA.

Repositorio GitHub de la entrega:

```text
https://github.com/carlooos28/back_graphql_grpc
```

## Objetivo

Construir una aplicacion web backend que permita crear, consultar, actualizar y eliminar productos usando GraphQL como mecanismo principal de comunicacion cliente-servidor.

## Tecnologias

- Java 17
- Spring Boot 3.3.5
- Spring for GraphQL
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

## URLs

- GraphiQL: http://localhost:8081/graphiql
- Endpoint GraphQL: http://localhost:8081/graphql
- Health: http://localhost:8081/api/health
- Swagger de apoyo: http://localhost:8081/swagger-ui/index.html

## Operaciones GraphQL

```graphql
type Query {
  productos: [Producto!]!
  productoPorId(id: ID!): Producto!
}

type Mutation {
  crearProducto(input: ProductoInput!): Producto!
  actualizarProducto(id: ID!, input: ProductoInput!): Producto!
  eliminarProducto(id: ID!): Boolean!
}
```

## Probar Con curl

Listar productos:

```bash
curl -X POST http://localhost:8081/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"query { productos { id nombre descripcion precio } }"}'
```

Crear producto:

```bash
curl -X POST http://localhost:8081/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"mutation { crearProducto(input: { nombre: \"Teclado mecanico\", descripcion: \"Teclado para programacion\", precio: 180000 }) { id nombre descripcion precio } }"}'
```

Consultar por id:

```bash
curl -X POST http://localhost:8081/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"query { productoPorId(id: 1) { id nombre descripcion precio } }"}'
```

Actualizar:

```bash
curl -X POST http://localhost:8081/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"mutation { actualizarProducto(id: 1, input: { nombre: \"Mouse ergonomico\", descripcion: \"Mouse inalambrico para oficina\", precio: 95000 }) { id nombre descripcion precio } }"}'
```

Eliminar:

```bash
curl -X POST http://localhost:8081/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"mutation { eliminarProducto(id: 1) }"}'
```

## Detener

```bash
docker-compose down
```

## Subir a GitHub

Este proyecto se sube junto con la aplicacion gRPC desde la carpeta raiz del trabajo:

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

1. Presentar esta aplicacion como la primera parte de la entrega: backend GraphQL para CRUD de productos.
2. Mostrar `pom.xml` y mencionar Spring Boot, Spring for GraphQL, Spring Data JPA, PostgreSQL y Docker.
3. Mostrar la entidad `Producto` y explicar sus campos: `id`, `nombre`, `descripcion`, `precio`.
4. Mostrar el repositorio JPA y explicar que Hibernate administra la tabla y las operaciones contra la base de datos.
5. Mostrar `schema.graphqls` y explicar las queries `productos`, `productoPorId` y las mutations `crearProducto`, `actualizarProducto`, `eliminarProducto`.
6. Mostrar `ProductoGraphqlController` y explicar que los metodos usan `@QueryMapping` y `@MutationMapping`.
7. Levantar el proyecto con `mvn -DskipTests package` y `docker-compose up --build`.
8. Probar en GraphiQL o con `curl`: crear, listar, consultar por id, actualizar y eliminar.
9. Mostrar la URL del repositorio: `https://github.com/carlooos28/back_graphql_grpc`.
10. Cerrar indicando que GraphQL permite pedir solo los campos necesarios y consultar informacion de forma declarativa.

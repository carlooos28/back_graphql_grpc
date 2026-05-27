package com.actividad.productoapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI productoApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Producto API - Actividad Unidad 4")
                        .version("1.0.0")
                        .description("API RESTful documentada con Swagger/OpenAPI para gestionar productos con Spring Boot, Hibernate, PostgreSQL y Docker.")
                        .contact(new Contact()
                                .name("Actividad académica")
                                .email("estudiante@example.com"))
                        .license(new License()
                                .name("Uso académico")
                                .url("https://opensource.org/licenses/MIT")));
    }
}

package com.actividad.productoapi.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Configuration
public class DatabaseConfig {

    @Bean
    public DataSource dataSource(
            @Value("${spring.datasource.url}") String url,
            @Value("${spring.datasource.username}") String username,
            @Value("${spring.datasource.password}") String password,
            @Value("${spring.datasource.driver-class-name}") String driverClassName,
            @Value("${app.database.init.max-attempts:30}") int maxAttempts,
            @Value("${app.database.init.delay-ms:5000}") long delayMs
    ) {
        waitForDatabase(url, username, password, maxAttempts, delayMs);

        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .driverClassName(driverClassName)
                .url(url)
                .username(username)
                .password(password)
                .build();
    }

    private void waitForDatabase(
            String url,
            String username,
            String password,
            int maxAttempts,
            long delayMs
    ) {
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try (Connection ignored = DriverManager.getConnection(url, username, password)) {
                return;
            } catch (SQLException exception) {
                if (attempt == maxAttempts) {
                    throw new IllegalStateException("No fue posible conectarse a la base de datos configurada.", exception);
                }

                try {
                    Thread.sleep(delayMs);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("La espera por la base de datos fue interrumpida.", interruptedException);
                }
            }
        }
    }
}

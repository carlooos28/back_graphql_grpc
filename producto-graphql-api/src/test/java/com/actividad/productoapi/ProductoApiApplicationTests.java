package com.actividad.productoapi;

import com.actividad.productoapi.dto.ProductoRequest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = WebEnvironment.MOCK)
@AutoConfigureMockMvc
class ProductoApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void crudProductoRest() throws Exception {
        ProductoRequest request = new ProductoRequest();
        request.setNombre("Camara web");
        request.setDescripcion("Camara HD para videollamadas");
        request.setPrecio(new BigDecimal("145000"));

        String createResponse = mockMvc.perform(post("/api/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode productoCreado = objectMapper.readTree(createResponse);
        Long productoId = productoCreado.get("id").asLong();
        assertThat(productoId).isPositive();

        mockMvc.perform(get("/api/productos/{id}", productoId))
                .andExpect(status().isOk())
                .andExpect(result -> {
                    JsonNode producto = objectMapper.readTree(result.getResponse().getContentAsString());
                    assertThat(producto.get("nombre").asText()).isEqualTo("Camara web");
                });

        mockMvc.perform(delete("/api/productos/{id}", productoId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/productos/{id}", productoId))
                .andExpect(status().isNotFound());
    }
}

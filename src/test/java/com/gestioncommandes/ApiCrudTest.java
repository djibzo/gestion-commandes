package com.gestioncommandes;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiCrudTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void crudClientsProductsOrdersAndDetails() throws Exception {
        long clientId = idOf(mockMvc.perform(post("/api/v1/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstname":"Ada","lastname":"Lovelace","email":"ada@example.com"}
                                """))
                .andExpect(status().isCreated())
                .andReturn());

        mockMvc.perform(get("/api/v1/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("ada@example.com"));

        mockMvc.perform(put("/api/v1/clients/{id}", clientId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstname":"Ada","lastname":"Byron","email":"ada.byron@example.com"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastname").value("Byron"));

        long productId = idOf(mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Clavier","price":25.50}
                                """))
                .andExpect(status().isCreated())
                .andReturn());

        long orderId = idOf(mockMvc.perform(post("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"date":"2026-12-06","clientId":%d}
                                """.formatted(clientId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.quantity").value(0))
                .andExpect(jsonPath("$.totalPrice").value(0.00))
                .andReturn());

        long detailId = idOf(mockMvc.perform(post("/api/v1/order-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"orderId":%d,"productId":%d,"quantite":2}
                                """.formatted(orderId, productId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.prix").value(25.50))
                .andReturn());

        mockMvc.perform(get("/api/v1/orders/{id}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantity").value(2))
                .andExpect(jsonPath("$.totalPrice").value(51.00));

        mockMvc.perform(put("/api/v1/order-details/{id}", detailId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"orderId":%d,"productId":%d,"quantite":1,"prix":10.00}
                                """.formatted(orderId, productId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantite").value(1));

        mockMvc.perform(get("/api/v1/orders/{id}", orderId))
                .andExpect(jsonPath("$.quantity").value(1))
                .andExpect(jsonPath("$.totalPrice").value(10.00));

        mockMvc.perform(delete("/api/v1/clients/{id}", clientId))
                .andExpect(status().isConflict());
        mockMvc.perform(delete("/api/v1/products/{id}", productId))
                .andExpect(status().isConflict());

        mockMvc.perform(delete("/api/v1/order-details/{id}", detailId))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/v1/orders/{id}", orderId))
                .andExpect(jsonPath("$.quantity").value(0))
                .andExpect(jsonPath("$.totalPrice").value(0.00));

        mockMvc.perform(delete("/api/v1/orders/{id}", orderId))
                .andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/v1/products/{id}", productId))
                .andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/v1/clients/{id}", clientId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/clients/{id}", clientId))
                .andExpect(status().isNotFound());
    }

    private long idOf(MvcResult result) throws Exception {
        return ((Number) JsonPath.read(result.getResponse().getContentAsString(), "$.id")).longValue();
    }
}

package com.example.orders;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(controllers = OrderController.class)
class OrderControllerTest {

    @Autowired
    private WebTestClient client;

    @Test
    void getOrder_returnsOk() {
        client.get().uri("/orders/123")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.orderId").isEqualTo("123")
                .jsonPath("$.totalAmount").isEqualTo(1500.50)
                .jsonPath("$.status").isEqualTo("CREATED")
                .jsonPath("$.sku").isEqualTo("SKU-101");
    }
}
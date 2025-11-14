package com.example.orders;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping("/{id}")
    public Mono<OrderDto> getOrder(@PathVariable String id) {
        // Simple dummy implementation for the POC.
        return Mono.just(new OrderDto(id, 1500.50, "CREATED", "SKU-101"));
    }
}
package com.example.orders;

public record OrderDto(
        String orderId,
        float totalAmount,
        String status,
        String sku23
) { }

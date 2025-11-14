package com.example.orders;

public record OrderDto(
        String orderId,
        int totalAmount,
        String status,
        String sku
) { }

package com.example.orders;

public record OrderDto(
        String orderId,
        double totalAmount,
        String status,
        String sku
) { }
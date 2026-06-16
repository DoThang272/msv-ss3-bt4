package com.example.orderservice.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class OrderRequestDTO {
    private Long customerId;
    private Long productId;
    private Integer quantity;
}
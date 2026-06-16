package com.example.orderservice.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class OrderResponseDTO {
    private Long id;
    private Long customerId;
    private Long productId;
    private LocalDateTime orderDate;
    private Double totalAmount;
}
package com.inventory_managment_system.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LowStockProductResponse {

    private Long id;

    private String name;

    private String sku;

    private Integer quantity;

    private BigDecimal price;

    private String categoryName;
}

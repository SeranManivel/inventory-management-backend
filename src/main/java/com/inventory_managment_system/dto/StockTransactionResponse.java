package com.inventory_managment_system.dto;

import com.inventory_managment_system.entity.StockTransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockTransactionResponse {

    private Long id;

    private Long productId;

    private String productName;

    private String sku;

    private StockTransactionType type;

    private Integer quantity;

    private String reference;

    private LocalDateTime transactionDate;
}
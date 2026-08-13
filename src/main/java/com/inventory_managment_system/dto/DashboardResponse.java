package com.inventory_managment_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private long totalProducts;

    private long totalCategories;

    private long totalSuppliers;

    private long lowStockProducts;

    private long totalStockIn;

    private long totalStockOut;
}

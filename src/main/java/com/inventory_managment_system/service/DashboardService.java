package com.inventory_managment_system.service;

import com.inventory_managment_system.dto.DashboardResponse;
import com.inventory_managment_system.dto.LowStockProductResponse;
import com.inventory_managment_system.entity.Product;
import com.inventory_managment_system.entity.StockTransactionType;
import com.inventory_managment_system.repository.CategoryRepository;
import com.inventory_managment_system.repository.ProductRepository;
import com.inventory_managment_system.repository.StockTransactionRepository;
import com.inventory_managment_system.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final StockTransactionRepository stockTransactionRepository;

    public DashboardResponse getDashboard() {

        long totalProducts = productRepository.count();

        long totalCategories = categoryRepository.count();

        long totalSuppliers = supplierRepository.count();

        long lowStockProducts = productRepository
                .countByQuantityLessThanEqual(5);

        long totalStockIn = stockTransactionRepository
                .findByType(StockTransactionType.STOCK_IN)
                .stream()
                .mapToLong(transaction -> transaction.getQuantity())
                .sum();

        long totalStockOut = stockTransactionRepository
                .findByType(StockTransactionType.STOCK_OUT)
                .stream()
                .mapToLong(transaction -> transaction.getQuantity())
                .sum();

        return DashboardResponse
                .builder()
                .totalProducts(totalProducts)
                .totalCategories(totalCategories)
                .totalSuppliers(totalSuppliers)
                .lowStockProducts(lowStockProducts)
                .totalStockIn(totalStockIn)
                .totalStockOut(totalStockOut)
                .build();
    }

    public List<LowStockProductResponse> getLowStockProducts() {

        List<Product> products =
                productRepository.findByQuantityLessThanEqual(5);

        return products.stream()
                .map(product -> LowStockProductResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .sku(product.getSku())
                        .quantity(product.getQuantity())
                        .price(product.getPrice())
                        .categoryName(product.getCategory().getName())
                        .build())
                .toList();
    }
}
package com.inventory_managment_system.repository;

import com.inventory_managment_system.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySku(String sku);

    Optional<Product> findBySku(String sku);

    long countByQuantityLessThanEqual(Integer quantity);

    List<Product> findByQuantityLessThanEqual(Integer quantity);

    List<Product> findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(
            String name,
            String sku
    );

    boolean existsByCategoryId(Long categoryId);
}
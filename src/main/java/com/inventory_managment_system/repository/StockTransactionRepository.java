package com.inventory_managment_system.repository;

import com.inventory_managment_system.entity.Product;
import com.inventory_managment_system.entity.StockTransaction;
import com.inventory_managment_system.entity.StockTransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockTransactionRepository extends JpaRepository<StockTransaction,Long> {

    List<StockTransaction> findByProductId(Long productId);

    List<StockTransaction> findByType(StockTransactionType type);

    boolean existsByProductId(Long productId);
}

package com.inventory_managment_system.service;

import com.inventory_managment_system.dto.StockTransactionRequest;
import com.inventory_managment_system.dto.StockTransactionResponse;
import com.inventory_managment_system.entity.Product;
import com.inventory_managment_system.entity.StockTransaction;
import com.inventory_managment_system.entity.StockTransactionType;
import com.inventory_managment_system.repository.ProductRepository;
import com.inventory_managment_system.repository.StockTransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StockTransactionService {

    private final StockTransactionRepository stockTransactionRepository;
    private final ProductRepository productRepository;

    @Transactional
    public StockTransactionResponse createTransaction(
            StockTransactionRequest request) {

        // Find product
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found with id: "
                                        + request.getProductId()
                        ));

        // STOCK_IN
        if (request.getType() == StockTransactionType.STOCK_IN) {

            product.setQuantity(
                    product.getQuantity() + request.getQuantity()
            );
        }

        // STOCK_OUT
        else if (request.getType() == StockTransactionType.STOCK_OUT) {

            if (product.getQuantity() < request.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock. Available stock: "
                                + product.getQuantity()
                );
            }

            product.setQuantity(
                    product.getQuantity() - request.getQuantity()
            );
        }

        // Save updated product quantity
        productRepository.save(product);

        // Create transaction record
        StockTransaction transaction = StockTransaction.builder()
                .product(product)
                .type(request.getType())
                .quantity(request.getQuantity())
                .reference(request.getReference())
                .transactionDate(LocalDateTime.now())
                .build();

        StockTransaction savedTransaction =
                stockTransactionRepository.save(transaction);

        return mapToResponse(savedTransaction);
    }

    public List<StockTransactionResponse> getTransactionsByProduct(
            Long productId) {

        if (!productRepository.existsById(productId)) {
            throw new RuntimeException(
                    "Product not found with id: " + productId
            );
        }

        return stockTransactionRepository
                .findByProductId(productId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<StockTransactionResponse> getAllTransactions() {

        return stockTransactionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private StockTransactionResponse mapToResponse(
            StockTransaction transaction) {

        Product product = transaction.getProduct();

        return StockTransactionResponse.builder()
                .id(transaction.getId())
                .productId(product.getId())
                .productName(product.getName())
                .sku(product.getSku())
                .type(transaction.getType())
                .quantity(transaction.getQuantity())
                .reference(transaction.getReference())
                .transactionDate(transaction.getTransactionDate())
                .build();
    }
}

package com.inventory_managment_system.controller;

import com.inventory_managment_system.dto.StockTransactionRequest;
import com.inventory_managment_system.dto.StockTransactionResponse;
import com.inventory_managment_system.service.StockTransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-transactions")
@RequiredArgsConstructor
public class StockTransactionController {

    private final StockTransactionService stockTransactionService;

    @PostMapping
    public ResponseEntity<StockTransactionResponse> createTransaction(
            @Valid @RequestBody StockTransactionRequest request) {

        StockTransactionResponse response =
                stockTransactionService.createTransaction(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<StockTransactionResponse>>
    getAllTransactions() {

        List<StockTransactionResponse> transactions =
                stockTransactionService.getAllTransactions();

        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<StockTransactionResponse>>
    getTransactionsByProduct(
            @PathVariable Long productId) {

        List<StockTransactionResponse> transactions =
                stockTransactionService
                        .getTransactionsByProduct(productId);

        return ResponseEntity.ok(transactions);
    }
}

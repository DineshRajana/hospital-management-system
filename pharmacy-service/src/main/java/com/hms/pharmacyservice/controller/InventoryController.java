package com.hms.pharmacyservice.controller;

import com.hms.pharmacyservice.dto.InventoryTransactionRequestDTO;
import com.hms.pharmacyservice.dto.InventoryTransactionResponseDTO;
import com.hms.pharmacyservice.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // Create inventory transaction
    @PostMapping("/transactions")
    public ResponseEntity<InventoryTransactionResponseDTO>
    createTransaction(
            @Valid @RequestBody InventoryTransactionRequestDTO requestDTO) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(inventoryService.createTransaction(requestDTO));
    }

    // Get all inventory transactions
    @GetMapping("/transactions")
    public ResponseEntity<List<InventoryTransactionResponseDTO>>
    getAllTransactions() {

        return ResponseEntity.ok(
                inventoryService.getAllTransactions());
    }

    // Get transaction by ID
    @GetMapping("/transactions/{id}")
    public ResponseEntity<InventoryTransactionResponseDTO>
    getTransactionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                inventoryService.getTransactionById(id));
    }

    // Get transactions for a medicine
    @GetMapping("/medicine/{medicineId}")
    public ResponseEntity<List<InventoryTransactionResponseDTO>>
    getTransactionsByMedicine(
            @PathVariable Long medicineId) {

        return ResponseEntity.ok(
                inventoryService.getTransactionsByMedicine(
                        medicineId));
    }
}
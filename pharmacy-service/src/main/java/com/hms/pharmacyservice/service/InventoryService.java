package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.InventoryTransactionRequestDTO;
import com.hms.pharmacyservice.dto.InventoryTransactionResponseDTO;

import java.util.List;

public interface InventoryService {

    InventoryTransactionResponseDTO createTransaction(
            InventoryTransactionRequestDTO requestDTO);

    InventoryTransactionResponseDTO getTransactionById(Long id);

    List<InventoryTransactionResponseDTO> getAllTransactions();

    List<InventoryTransactionResponseDTO> getTransactionsByMedicine(
            Long medicineId);
}
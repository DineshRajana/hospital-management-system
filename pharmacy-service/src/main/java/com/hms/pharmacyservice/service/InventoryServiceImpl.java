package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.InventoryTransactionRequestDTO;
import com.hms.pharmacyservice.dto.InventoryTransactionResponseDTO;
import com.hms.pharmacyservice.entity.InventoryTransaction;
import com.hms.pharmacyservice.entity.InventoryTransactionType;
import com.hms.pharmacyservice.entity.Medicine;
import com.hms.pharmacyservice.exception.MedicineNotFoundException;
import com.hms.pharmacyservice.repository.InventoryTransactionRepository;
import com.hms.pharmacyservice.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final InventoryTransactionRepository
            inventoryTransactionRepository;

    private final MedicineRepository medicineRepository;

    @Override
    public InventoryTransactionResponseDTO createTransaction(
            InventoryTransactionRequestDTO requestDTO) {

        Medicine medicine =
                medicineRepository.findById(requestDTO.getMedicineId())
                        .orElseThrow(() ->
                                new MedicineNotFoundException(
                                        "Medicine not found with id "
                                                + requestDTO.getMedicineId()));

        InventoryTransactionType type =
                requestDTO.getTransactionType();

        /*
         * STOCK IN
         */
        if (type == InventoryTransactionType.STOCK_IN) {

            medicine.setStockQuantity(
                    medicine.getStockQuantity()
                            + requestDTO.getQuantity()
            );
        }

        /*
         * STOCK OUT
         */
        else if (type == InventoryTransactionType.STOCK_OUT) {

            if (medicine.getStockQuantity()
                    < requestDTO.getQuantity()) {

                throw new IllegalStateException(
                        "Insufficient stock for medicine "
                                + medicine.getMedicineName()
                );
            }

            medicine.setStockQuantity(
                    medicine.getStockQuantity()
                            - requestDTO.getQuantity()
            );
        }

        /*
         * ADJUSTMENT
         *
         * For now quantity is treated as a positive adjustment.
         * We will improve this later with explicit
         * INCREASE / DECREASE adjustment types.
         */
        else if (type == InventoryTransactionType.ADJUSTMENT) {

            medicine.setStockQuantity(
                    medicine.getStockQuantity()
                            + requestDTO.getQuantity()
            );
        }

        medicineRepository.save(medicine);

        InventoryTransaction transaction =
                InventoryTransaction.builder()
                        .medicineId(
                                requestDTO.getMedicineId())
                        .batchNumber(
                                requestDTO.getBatchNumber())
                        .transactionType(type)
                        .quantity(
                                requestDTO.getQuantity())
                        .unitPrice(
                                requestDTO.getUnitPrice())
                        .referenceNumber(
                                requestDTO.getReferenceNumber())
                        .reason(
                                requestDTO.getReason())
                        .supplierName(
                                requestDTO.getSupplierName())
                        .transactionDate(
                                LocalDateTime.now())
                        .expiryDate(
                                requestDTO.getExpiryDate())
                        .active(true)
                        .build();

        InventoryTransaction savedTransaction =
                inventoryTransactionRepository.save(transaction);

        return toResponse(savedTransaction);
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryTransactionResponseDTO getTransactionById(
            Long id) {

        InventoryTransaction transaction =
                inventoryTransactionRepository.findById(id)
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "Inventory transaction not found with id "
                                                + id));

        return toResponse(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryTransactionResponseDTO>
    getAllTransactions() {

        return inventoryTransactionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryTransactionResponseDTO>
    getTransactionsByMedicine(Long medicineId) {

        return inventoryTransactionRepository
                .findByMedicineIdOrderByTransactionDateDesc(medicineId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private InventoryTransactionResponseDTO toResponse(
            InventoryTransaction transaction) {

        return InventoryTransactionResponseDTO.builder()
                .id(transaction.getId())
                .medicineId(
                        transaction.getMedicineId())
                .batchNumber(
                        transaction.getBatchNumber())
                .transactionType(
                        transaction.getTransactionType())
                .quantity(
                        transaction.getQuantity())
                .unitPrice(
                        transaction.getUnitPrice())
                .referenceNumber(
                        transaction.getReferenceNumber())
                .reason(
                        transaction.getReason())
                .supplierName(
                        transaction.getSupplierName())
                .expiryDate(
                        transaction.getExpiryDate())
                .transactionDate(
                        transaction.getTransactionDate())
                .build();
    }
}
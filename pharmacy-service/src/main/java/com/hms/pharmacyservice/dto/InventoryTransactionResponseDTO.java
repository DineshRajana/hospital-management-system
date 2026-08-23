package com.hms.pharmacyservice.dto;

import com.hms.pharmacyservice.entity.InventoryTransactionType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryTransactionResponseDTO {

    private Long id;

    private Long medicineId;

    private String batchNumber;

    private InventoryTransactionType transactionType;

    private Integer quantity;

    private Double unitPrice;

    private String referenceNumber;

    private String reason;

    private String supplierName;

    private LocalDate expiryDate;

    private LocalDateTime transactionDate;
}
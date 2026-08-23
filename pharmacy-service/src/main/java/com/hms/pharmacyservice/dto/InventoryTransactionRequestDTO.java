package com.hms.pharmacyservice.dto;

import com.hms.pharmacyservice.entity.InventoryTransactionType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryTransactionRequestDTO {

    @NotNull(message = "Medicine ID is required")
    private Long medicineId;

    @NotBlank(message = "Batch number is required")
    private String batchNumber;

    @NotNull(message = "Transaction type is required")
    private InventoryTransactionType transactionType;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be greater than zero")
    private Integer quantity;

    @PositiveOrZero(message = "Unit price cannot be negative")
    private Double unitPrice;

    private String referenceNumber;

    private String reason;

    private String supplierName;

    private LocalDate expiryDate;
}
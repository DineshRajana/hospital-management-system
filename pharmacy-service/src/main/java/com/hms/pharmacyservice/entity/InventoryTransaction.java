package com.hms.pharmacyservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long medicineId;

    @Column(nullable = false)
    private String batchNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InventoryTransactionType transactionType;

    @Column(nullable = false)
    private Integer quantity;

    private Double unitPrice;

    private String referenceNumber;

    private String reason;

    private String supplierName;

    private LocalDate expiryDate;

    @Column(nullable = false)
    private LocalDateTime transactionDate;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
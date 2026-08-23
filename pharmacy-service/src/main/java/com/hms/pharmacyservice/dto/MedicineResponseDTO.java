package com.hms.pharmacyservice.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicineResponseDTO {

    private Long id;

    private String medicineCode;

    private String medicineName;

    private String genericName;

    private String manufacturer;

    private String category;

    private Double unitPrice;

    private Integer stockQuantity;

    private Integer reorderLevel;

    private LocalDate expiryDate;

    private Boolean active;
}
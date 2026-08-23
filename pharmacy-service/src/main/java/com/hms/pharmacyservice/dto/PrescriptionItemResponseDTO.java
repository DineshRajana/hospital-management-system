package com.hms.pharmacyservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionItemResponseDTO {

    private Long id;

    private Long medicineId;

    private Integer quantity;

    private String dosage;

    private String frequency;

    private Integer durationDays;

    private String instructions;

    private Integer dispensedQuantity;
}
package com.hms.pharmacyservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DispensingItemResponseDTO {

    private Long id;

    private Long prescriptionItemId;

    private Long medicineId;

    private Integer quantity;
}
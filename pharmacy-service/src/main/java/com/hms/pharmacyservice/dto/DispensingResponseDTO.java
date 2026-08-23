package com.hms.pharmacyservice.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DispensingResponseDTO {

    private Long id;

    private Long prescriptionId;

    private Long patientId;

    private Long pharmacistId;

    private LocalDateTime dispensingDate;

    private String notes;

    private List<DispensingItemResponseDTO> items;
}
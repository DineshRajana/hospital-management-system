package com.hms.pharmacyservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionItemRequestDTO {

    @NotNull
    private Long medicineId;

    @NotNull
    @Min(1)
    private Integer quantity;

    @NotBlank
    private String dosage;

    @NotBlank
    private String frequency;

    @NotNull
    @Min(1)
    private Integer durationDays;

    private String instructions;
}
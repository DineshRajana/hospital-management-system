package com.hms.pharmacyservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DispensingRequestDTO {

    @NotNull
    private Long prescriptionId;

    @Valid
    @NotEmpty
    private List<DispensingItemRequestDTO> items;

    private String notes;
}
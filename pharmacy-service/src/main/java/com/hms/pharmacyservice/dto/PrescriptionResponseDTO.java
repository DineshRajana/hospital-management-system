package com.hms.pharmacyservice.dto;

import com.hms.pharmacyservice.entity.PrescriptionStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionResponseDTO {

    private Long id;

    private Long patientId;

    private Long doctorId;

    private Long appointmentId;

    private LocalDateTime prescriptionDate;

    private String notes;

    private PrescriptionStatus status;

    private List<PrescriptionItemResponseDTO> items;
}
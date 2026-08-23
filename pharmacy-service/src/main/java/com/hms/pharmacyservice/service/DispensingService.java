package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.DispensingRequestDTO;
import com.hms.pharmacyservice.dto.DispensingResponseDTO;

import java.util.List;

public interface DispensingService {

    DispensingResponseDTO createDispensing(
            DispensingRequestDTO requestDTO,
            Long pharmacistId);

    DispensingResponseDTO getDispensingById(Long id);

    List<DispensingResponseDTO> getAllDispensings();

    List<DispensingResponseDTO> getDispensingsByPrescription(
            Long prescriptionId);

    List<DispensingResponseDTO> getDispensingsByPatient(
            Long patientId);
}
package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.PrescriptionRequestDTO;
import com.hms.pharmacyservice.dto.PrescriptionResponseDTO;

import java.util.List;

public interface PrescriptionService {

    PrescriptionResponseDTO createPrescription(
            PrescriptionRequestDTO requestDTO);

    PrescriptionResponseDTO getPrescriptionById(
            Long id);

    List<PrescriptionResponseDTO> getAllPrescriptions();

    List<PrescriptionResponseDTO> getPrescriptionsByPatient(
            Long patientId);

    List<PrescriptionResponseDTO> getPrescriptionsByDoctor(
            Long doctorId);

    List<PrescriptionResponseDTO> getPrescriptionsByAppointment(
            Long appointmentId);

    PrescriptionResponseDTO cancelPrescription(
            Long id);
}
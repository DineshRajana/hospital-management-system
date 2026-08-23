package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.PrescriptionItemRequestDTO;
import com.hms.pharmacyservice.dto.PrescriptionItemResponseDTO;
import com.hms.pharmacyservice.dto.PrescriptionRequestDTO;
import com.hms.pharmacyservice.dto.PrescriptionResponseDTO;
import com.hms.pharmacyservice.entity.Prescription;
import com.hms.pharmacyservice.entity.PrescriptionItem;
import com.hms.pharmacyservice.entity.PrescriptionStatus;
import com.hms.pharmacyservice.repository.PrescriptionItemRepository;
import com.hms.pharmacyservice.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PrescriptionServiceImpl
        implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    private final PrescriptionItemRepository prescriptionItemRepository;

    @Override
    public PrescriptionResponseDTO createPrescription(
            PrescriptionRequestDTO requestDTO) {

        Prescription prescription = Prescription.builder()
                .patientId(requestDTO.getPatientId())
                .doctorId(requestDTO.getDoctorId())
                .appointmentId(requestDTO.getAppointmentId())
                .prescriptionDate(LocalDateTime.now())
                .notes(requestDTO.getNotes())
                .status(PrescriptionStatus.ACTIVE)
                .build();

        Prescription savedPrescription =
                prescriptionRepository.save(prescription);

        List<PrescriptionItem> items =
                requestDTO.getItems()
                        .stream()
                        .map(itemDTO ->
                                createPrescriptionItem(
                                        savedPrescription,
                                        itemDTO))
                        .toList();

        prescriptionItemRepository.saveAll(items);

        savedPrescription.setStatus(
                PrescriptionStatus.ACTIVE);

        return toResponse(savedPrescription);
    }

    private PrescriptionItem createPrescriptionItem(
            Prescription prescription,
            PrescriptionItemRequestDTO itemDTO) {

        return PrescriptionItem.builder()
                .prescription(prescription)
                .medicineId(itemDTO.getMedicineId())
                .quantity(itemDTO.getQuantity())
                .dosage(itemDTO.getDosage())
                .frequency(itemDTO.getFrequency())
                .durationDays(itemDTO.getDurationDays())
                .instructions(itemDTO.getInstructions())
                .dispensedQuantity(0)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public PrescriptionResponseDTO getPrescriptionById(
            Long id) {

        Prescription prescription =
                prescriptionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Prescription not found with id "
                                                + id));

        return toResponse(prescription);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponseDTO> getAllPrescriptions() {

        return prescriptionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponseDTO>
    getPrescriptionsByPatient(Long patientId) {

        return prescriptionRepository
                .findByPatientId(patientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponseDTO>
    getPrescriptionsByDoctor(Long doctorId) {

        return prescriptionRepository
                .findByDoctorId(doctorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponseDTO>
    getPrescriptionsByAppointment(Long appointmentId) {

        return prescriptionRepository
                .findByAppointmentId(appointmentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public PrescriptionResponseDTO cancelPrescription(Long id) {

        Prescription prescription =
                prescriptionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Prescription not found with id "
                                                + id));

        if (prescription.getStatus()
                == PrescriptionStatus.DISPENSED) {

            throw new IllegalStateException(
                    "Dispensed prescription cannot be cancelled");
        }

        prescription.setStatus(
                PrescriptionStatus.CANCELLED);

        return toResponse(prescriptionRepository.save(
                prescription));
    }

    private PrescriptionResponseDTO toResponse(
            Prescription prescription) {

        List<PrescriptionItemResponseDTO> items =
                prescriptionItemRepository
                        .findByPrescriptionId(
                                prescription.getId())
                        .stream()
                        .map(this::toItemResponse)
                        .toList();

        return PrescriptionResponseDTO.builder()
                .id(prescription.getId())
                .patientId(prescription.getPatientId())
                .doctorId(prescription.getDoctorId())
                .appointmentId(prescription.getAppointmentId())
                .prescriptionDate(
                        prescription.getPrescriptionDate())
                .notes(prescription.getNotes())
                .status(prescription.getStatus())
                .items(items)
                .build();
    }

    private PrescriptionItemResponseDTO toItemResponse(
            PrescriptionItem item) {

        return PrescriptionItemResponseDTO.builder()
                .id(item.getId())
                .medicineId(item.getMedicineId())
                .quantity(item.getQuantity())
                .dosage(item.getDosage())
                .frequency(item.getFrequency())
                .durationDays(item.getDurationDays())
                .instructions(item.getInstructions())
                .dispensedQuantity(
                        item.getDispensedQuantity())
                .build();
    }
}
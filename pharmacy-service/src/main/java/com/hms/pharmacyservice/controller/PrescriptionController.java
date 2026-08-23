package com.hms.pharmacyservice.controller;

import com.hms.pharmacyservice.dto.PrescriptionRequestDTO;
import com.hms.pharmacyservice.dto.PrescriptionResponseDTO;
import com.hms.pharmacyservice.service.PrescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    // =========================================================
    // Create Prescription
    // =========================================================

    @PostMapping
    public ResponseEntity<PrescriptionResponseDTO> createPrescription(
            @Valid @RequestBody PrescriptionRequestDTO requestDTO) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        prescriptionService
                                .createPrescription(requestDTO)
                );
    }

    // =========================================================
    // Get All Prescriptions
    // =========================================================

    @GetMapping
    public ResponseEntity<List<PrescriptionResponseDTO>>
    getAllPrescriptions() {

        return ResponseEntity.ok(
                prescriptionService.getAllPrescriptions()
        );
    }

    // =========================================================
    // Get Prescription By ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionResponseDTO>
    getPrescriptionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                prescriptionService
                        .getPrescriptionById(id)
        );
    }

    // =========================================================
    // Get Prescriptions By Patient
    // =========================================================

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<PrescriptionResponseDTO>>
    getPrescriptionsByPatient(
            @PathVariable Long patientId) {

        return ResponseEntity.ok(
                prescriptionService
                        .getPrescriptionsByPatient(patientId)
        );
    }

    // =========================================================
    // Get Prescriptions By Doctor
    // =========================================================

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<PrescriptionResponseDTO>>
    getPrescriptionsByDoctor(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(
                prescriptionService
                        .getPrescriptionsByDoctor(doctorId)
        );
    }

    // =========================================================
    // Get Prescriptions By Appointment
    // =========================================================

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<List<PrescriptionResponseDTO>>
    getPrescriptionsByAppointment(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(
                prescriptionService
                        .getPrescriptionsByAppointment(
                                appointmentId
                        )
        );
    }

    // =========================================================
    // Cancel Prescription
    // =========================================================

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<PrescriptionResponseDTO>
    cancelPrescription(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                prescriptionService
                        .cancelPrescription(id)
        );
    }
}

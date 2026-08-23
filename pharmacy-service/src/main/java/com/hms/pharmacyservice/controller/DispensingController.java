package com.hms.pharmacyservice.controller;

import com.hms.pharmacyservice.dto.DispensingRequestDTO;
import com.hms.pharmacyservice.dto.DispensingResponseDTO;
import com.hms.pharmacyservice.service.DispensingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dispensing")
@RequiredArgsConstructor
public class DispensingController {

    private final DispensingService dispensingService;

    // =========================================================
    // Create Dispensing
    // =========================================================

    @PostMapping
    public ResponseEntity<DispensingResponseDTO> createDispensing(
            @Valid @RequestBody DispensingRequestDTO requestDTO,
            @RequestHeader(value = "X-Pharmacist-Id", required = false)
            Long pharmacistId) {

        if (pharmacistId == null) {
            throw new IllegalArgumentException(
                    "X-Pharmacist-Id header is required"
            );
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        dispensingService.createDispensing(
                                requestDTO,
                                pharmacistId
                        )
                );
    }

    // =========================================================
    // Get Dispensing By ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<DispensingResponseDTO>
    getDispensingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                dispensingService.getDispensingById(id)
        );
    }

    // =========================================================
    // Get All Dispensings
    // =========================================================

    @GetMapping
    public ResponseEntity<List<DispensingResponseDTO>>
    getAllDispensings() {

        return ResponseEntity.ok(
                dispensingService.getAllDispensings()
        );
    }

    // =========================================================
    // Get By Prescription
    // =========================================================

    @GetMapping("/prescription/{prescriptionId}")
    public ResponseEntity<List<DispensingResponseDTO>>
    getDispensingsByPrescription(
            @PathVariable Long prescriptionId) {

        return ResponseEntity.ok(
                dispensingService
                        .getDispensingsByPrescription(
                                prescriptionId
                        )
        );
    }

    // =========================================================
    // Get By Patient
    // =========================================================

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<DispensingResponseDTO>>
    getDispensingsByPatient(
            @PathVariable Long patientId) {

        return ResponseEntity.ok(
                dispensingService
                        .getDispensingsByPatient(
                                patientId
                        )
        );
    }
}
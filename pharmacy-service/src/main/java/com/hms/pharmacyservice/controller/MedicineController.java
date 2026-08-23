package com.hms.pharmacyservice.controller;

import com.hms.pharmacyservice.dto.MedicineRequestDTO;
import com.hms.pharmacyservice.dto.MedicineResponseDTO;
import com.hms.pharmacyservice.service.MedicineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    // =========================================================
    // CREATE MEDICINE
    // =========================================================

    @PostMapping
    public ResponseEntity<MedicineResponseDTO> createMedicine(
            @Valid @RequestBody MedicineRequestDTO requestDTO) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(medicineService.createMedicine(requestDTO));
    }

    // =========================================================
    // GET ALL MEDICINES
    // =========================================================

    @GetMapping
    public ResponseEntity<List<MedicineResponseDTO>> getAllMedicines() {

        return ResponseEntity.ok(
                medicineService.getAllMedicines());
    }

    // =========================================================
    // GET ACTIVE MEDICINES
    // =========================================================

    @GetMapping("/active")
    public ResponseEntity<List<MedicineResponseDTO>> getActiveMedicines() {

        return ResponseEntity.ok(
                medicineService.getActiveMedicines());
    }

    // =========================================================
    // SEARCH MEDICINES
    // =========================================================

    @GetMapping("/search")
    public ResponseEntity<List<MedicineResponseDTO>> searchMedicines(
            @RequestParam String name) {

        return ResponseEntity.ok(
                medicineService.searchMedicines(name));
    }

    // =========================================================
    // GET MEDICINES BY CATEGORY
    // =========================================================

    @GetMapping("/category/{category}")
    public ResponseEntity<List<MedicineResponseDTO>>
    getMedicinesByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                medicineService.getMedicinesByCategory(category));
    }

    // =========================================================
    // GET LOW-STOCK MEDICINES
    // =========================================================

    @GetMapping("/low-stock")
    public ResponseEntity<List<MedicineResponseDTO>>
    getLowStockMedicines() {

        return ResponseEntity.ok(
                medicineService.getLowStockMedicines());
    }

    // =========================================================
    // GET MEDICINE BY ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<MedicineResponseDTO> getMedicineById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                medicineService.getMedicineById(id));
    }

    // =========================================================
    // UPDATE MEDICINE
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<MedicineResponseDTO> updateMedicine(
            @PathVariable Long id,
            @Valid @RequestBody MedicineRequestDTO requestDTO) {

        return ResponseEntity.ok(
                medicineService.updateMedicine(id, requestDTO));
    }

    // =========================================================
    // DEACTIVATE MEDICINE
    // =========================================================

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateMedicine(
            @PathVariable Long id) {

        medicineService.deactivateMedicine(id);

        return ResponseEntity.noContent().build();
    }

    // =========================================================
    // ACTIVATE MEDICINE
    // =========================================================

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateMedicine(
            @PathVariable Long id) {

        medicineService.activateMedicine(id);

        return ResponseEntity.noContent().build();
    }
}
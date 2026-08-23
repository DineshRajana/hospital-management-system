package com.hms.patientservice.controller;

import com.hms.patientservice.dto.PatientRequestDTO;
import com.hms.patientservice.dto.PatientResponseDTO;
import com.hms.patientservice.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@Validated
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public PatientResponseDTO savePatient(
            @Valid @RequestBody PatientRequestDTO patientRequestDTO) {

        return patientService.savePatient(patientRequestDTO);
    }

    @GetMapping
    public List<PatientResponseDTO> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public PatientResponseDTO getPatientById(
            @PathVariable Long id) {

        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public PatientResponseDTO updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequestDTO patientRequestDTO) {

        return patientService.updatePatient(
                id,
                patientRequestDTO
        );
    }

    @DeleteMapping("/{id}")
    public void deletePatient(
            @PathVariable Long id) {

        patientService.deletePatient(id);
    }
}
package com.hms.patientservice.service;

import com.hms.patientservice.dto.PatientRequestDTO;
import com.hms.patientservice.dto.PatientResponseDTO;
import com.hms.patientservice.entity.Patient;
import com.hms.patientservice.exception.PatientNotFoundException;
import com.hms.patientservice.mapper.PatientMapper;
import com.hms.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public PatientResponseDTO savePatient(PatientRequestDTO dto) {

        Patient patient = PatientMapper.toEntity(dto);

        Patient savedPatient = patientRepository.save(patient);

        return PatientMapper.toResponse(savedPatient);
    }

    public List<PatientResponseDTO> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(PatientMapper::toResponse)
                .toList();
    }

    public PatientResponseDTO getPatientById(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new PatientNotFoundException("Patient not found with id : " + id));

        return PatientMapper.toResponse(patient);
    }
}
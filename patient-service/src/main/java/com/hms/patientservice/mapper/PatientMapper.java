package com.hms.patientservice.mapper;

import com.hms.patientservice.dto.PatientRequestDTO;
import com.hms.patientservice.dto.PatientResponseDTO;
import com.hms.patientservice.entity.Patient;

public class PatientMapper {

    private PatientMapper() {
        // Utility class
    }

    public static Patient toEntity(PatientRequestDTO dto) {

        Patient patient = new Patient();

        patient.setFirstName(dto.getFirstName());
        patient.setLastName(dto.getLastName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setMobile(dto.getMobile());
        patient.setBloodGroup(dto.getBloodGroup());
        patient.setAddress(dto.getAddress());

        return patient;
    }

    public static PatientResponseDTO toResponse(Patient patient) {

        PatientResponseDTO dto = new PatientResponseDTO();

        dto.setId(patient.getId());
        dto.setMrdNumber(patient.getMrdNumber());
        dto.setFirstName(patient.getFirstName());
        dto.setLastName(patient.getLastName());
        dto.setAge(patient.getAge());
        dto.setGender(patient.getGender());
        dto.setMobile(patient.getMobile());
        dto.setBloodGroup(patient.getBloodGroup());
        dto.setAddress(patient.getAddress());

        return dto;
    }
}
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
    private final MrdNumberService mrdNumberService;

    public PatientService(
            PatientRepository patientRepository,
            MrdNumberService mrdNumberService) {

        this.patientRepository = patientRepository;
        this.mrdNumberService = mrdNumberService;
    }

    public PatientResponseDTO savePatient(PatientRequestDTO dto) {

        Patient patient = PatientMapper.toEntity(dto);

        patient.setMrdNumber(
                mrdNumberService.generateMrdNumber()
        );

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
                        new PatientNotFoundException(
                                "Patient not found with id : " + id));

        return PatientMapper.toResponse(patient);
    }

    public PatientResponseDTO updatePatient(
            Long id,
            PatientRequestDTO dto) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new PatientNotFoundException(
                                "Patient not found with id : " + id));

        patient.setFirstName(dto.getFirstName());
        patient.setLastName(dto.getLastName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setMobile(dto.getMobile());
        patient.setBloodGroup(dto.getBloodGroup());
        patient.setAddress(dto.getAddress());

        Patient updatedPatient = patientRepository.save(patient);

        return PatientMapper.toResponse(updatedPatient);
    }

    public void deletePatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new PatientNotFoundException(
                                "Patient not found with id : " + id));

        patientRepository.delete(patient);
    }
}
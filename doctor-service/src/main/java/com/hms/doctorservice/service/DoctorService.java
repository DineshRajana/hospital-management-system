package com.hms.doctorservice.service;

import com.hms.doctorservice.dto.DoctorRequestDTO;
import com.hms.doctorservice.dto.DoctorResponseDTO;

import java.util.List;

public interface DoctorService {

    DoctorResponseDTO createDoctor(DoctorRequestDTO doctorRequestDTO);

    List<DoctorResponseDTO> getAllDoctors();

    DoctorResponseDTO getDoctorById(Long id);

    DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO doctorRequestDTO);

    void deleteDoctor(Long id);

    List<DoctorResponseDTO> getDoctorsBySpecialization(String specialization);
}
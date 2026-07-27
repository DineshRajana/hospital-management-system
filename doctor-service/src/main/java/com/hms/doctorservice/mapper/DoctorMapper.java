package com.hms.doctorservice.mapper;

import com.hms.doctorservice.dto.DoctorRequestDTO;
import com.hms.doctorservice.dto.DoctorResponseDTO;
import com.hms.doctorservice.entity.Doctor;

public class DoctorMapper {

    public static Doctor toEntity(DoctorRequestDTO dto) {

        return Doctor.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .mobile(dto.getMobile())
                .gender(dto.getGender())
                .specialization(dto.getSpecialization())
                .qualification(dto.getQualification())
                .experience(dto.getExperience())
                .department(dto.getDepartment())
                .consultationFee(dto.getConsultationFee())
                .available(true)
                .build();
    }

    public static DoctorResponseDTO toResponse(Doctor doctor) {

        return DoctorResponseDTO.builder()
                .id(doctor.getId())
                .firstName(doctor.getFirstName())
                .lastName(doctor.getLastName())
                .email(doctor.getEmail())
                .mobile(doctor.getMobile())
                .gender(doctor.getGender())
                .specialization(doctor.getSpecialization())
                .qualification(doctor.getQualification())
                .experience(doctor.getExperience())
                .department(doctor.getDepartment())
                .consultationFee(doctor.getConsultationFee())
                .available(doctor.getAvailable())
                .build();
    }
}
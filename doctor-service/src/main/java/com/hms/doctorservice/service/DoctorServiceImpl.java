package com.hms.doctorservice.service;

import com.hms.doctorservice.dto.DoctorRequestDTO;
import com.hms.doctorservice.dto.DoctorResponseDTO;
import com.hms.doctorservice.entity.Doctor;
import com.hms.doctorservice.mapper.DoctorMapper;
import com.hms.doctorservice.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO) {

        doctorRepository.findByEmail(requestDTO.getEmail())
                .ifPresent(d -> {
                    throw new RuntimeException("Doctor with email already exists");
                });

        doctorRepository.findByMobile(requestDTO.getMobile())
                .ifPresent(d -> {
                    throw new RuntimeException("Doctor with mobile already exists");
                });

        Doctor doctor = DoctorMapper.toEntity(requestDTO);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(savedDoctor);
    }

    @Override
    public List<DoctorResponseDTO> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(DoctorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorResponseDTO getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found with id : " + id));

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO requestDTO) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found with id : " + id));

        doctor.setFirstName(requestDTO.getFirstName());
        doctor.setLastName(requestDTO.getLastName());
        doctor.setEmail(requestDTO.getEmail());
        doctor.setMobile(requestDTO.getMobile());
        doctor.setGender(requestDTO.getGender());
        doctor.setSpecialization(requestDTO.getSpecialization());
        doctor.setQualification(requestDTO.getQualification());
        doctor.setExperience(requestDTO.getExperience());
        doctor.setDepartment(requestDTO.getDepartment());
        doctor.setConsultationFee(requestDTO.getConsultationFee());

        Doctor updatedDoctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(updatedDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found with id : " + id));

        doctorRepository.delete(doctor);
    }

    @Override
    public List<DoctorResponseDTO> getDoctorsBySpecialization(String specialization) {

        return doctorRepository.findBySpecialization(specialization)
                .stream()
                .map(DoctorMapper::toResponse)
                .collect(Collectors.toList());
    }
}
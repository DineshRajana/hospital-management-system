package com.hms.doctorservice.repository;

import com.hms.doctorservice.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByEmail(String email);

    Optional<Doctor> findByMobile(String mobile);

    List<Doctor> findBySpecialization(String specialization);

    List<Doctor> findByDepartment(String department);
}
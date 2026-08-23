package com.hms.pharmacyservice.repository;

import com.hms.pharmacyservice.entity.Prescription;
import com.hms.pharmacyservice.entity.PrescriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository
        extends JpaRepository<Prescription, Long> {

    List<Prescription> findByPatientId(Long patientId);

    List<Prescription> findByDoctorId(Long doctorId);

    List<Prescription> findByAppointmentId(Long appointmentId);

    List<Prescription> findByStatus(PrescriptionStatus status);
}